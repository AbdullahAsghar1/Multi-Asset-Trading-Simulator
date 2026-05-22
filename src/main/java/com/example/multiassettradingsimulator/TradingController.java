package com.example.multiassettradingsimulator;

import com.example.multiassettradingsimulator.logic.Holding;
import com.example.multiassettradingsimulator.logic.Portfolio;
import com.example.multiassettradingsimulator.models.Asset;
import com.example.multiassettradingsimulator.models.Commodity;
import com.example.multiassettradingsimulator.models.CryptoCurrency;
import com.example.multiassettradingsimulator.models.Stock;
import com.example.multiassettradingsimulator.models.Forex;
import com.example.multiassettradingsimulator.users.Trader;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Optional;

public class TradingController {

    //table that has market Assets from which we can buy Assets
    @FXML
    private TableView<Asset> marketTable;

    @FXML private TableColumn<Asset, String> columnName;
    @FXML private TableColumn<Asset, String> columnSymbol;
    @FXML private TableColumn<Asset, Double> columnPrice;
    @FXML private TableColumn<Asset, String> columnType;
    @FXML private TableColumn<Asset, Double> columnVolatility;
    @FXML private TableColumn<Asset, String> columnChange;

    //Table that shows portfolio Assets
    @FXML
    private TableView<Holding> portfolioTable;


    @FXML private TableColumn<Holding, String> portAsset;
    @FXML private TableColumn<Holding, Double> portQuantity;
    @FXML private TableColumn<Holding, Double> portBuyPrice;
    @FXML private TableColumn<Holding, Double> portTotalValue;

    @FXML
    private Label userNameLabel;

    @FXML
    private Button buyButton;

    @FXML
    private Button sellButton;

    @FXML
    private Button nextDayButton;

    @FXML
    private Button exitButton;

    @FXML
    private Label totalProfitLabel;


    private Trader activeTrader;
    private ObservableList<Asset> marketItemsList;

    // The method ahead will load everytime we run this application
    @FXML
    public void initialize() {
        //Initializing the activeTrader we defined ahead and giving a starting balance.
        activeTrader = new Trader("T101", "Abdullah");
        activeTrader.depositCash(100000.0);

        userNameLabel.setText(activeTrader.getUserName() + " | Cash: $" + String.format("%.2f", activeTrader.getCashBalance()));

        //Mapping the Market Table columns to asset properties.
        columnName.setCellValueFactory(new PropertyValueFactory<>("name"));
        columnSymbol.setCellValueFactory(new PropertyValueFactory<>("symbol"));
        columnPrice.setCellValueFactory(new PropertyValueFactory<>("currentPrice"));
        columnType.setCellValueFactory(new PropertyValueFactory<>("assetType"));
        columnVolatility.setCellValueFactory(new PropertyValueFactory<>("volatilityRate"));
        columnChange.setCellValueFactory(cellData -> {
            double movement = cellData.getValue().getPriceMovementPercentage();
            return new javafx.beans.property.SimpleStringProperty(String.format("%.2f%%", movement));
        });
        columnChange.setCellFactory(col -> new TableCell<Asset, String>() {
            @Override
            protected void updateItem(String value, boolean empty) {
                super.updateItem(value, empty);
                if (empty || value == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(value);
                    if (value.startsWith("-")) {
                        setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
                    } else if (value.equals("0.00%")) {
                        setStyle("-fx-text-fill: black;");
                    } else {
                        setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");
                    }
                }
            }
        });

        //  Mapping the portfolio table to display Holding objects of the trader.
        portAsset.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getAsset().getName()));
        portQuantity.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getQuantity()));
        portBuyPrice.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getPurchasePrice()));
        portTotalValue.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().calculateHoldingValue()));

        // Creating the Asset Objects
        marketItemsList = FXCollections.observableArrayList(
                new CryptoCurrency("Bitcoin", "BTC", 64250.0, 1250000000.0, "Proof of Work", 0.08),
                new CryptoCurrency("Ethereum", "ETH", 3450.0, 415000000.0, "Proof of Stake", 0.06),
                new Stock("Apple Inc.", "AAPL", 178.20, 2700000000.0, "Technology", 15000000.0, 0.005),
                new Stock("NVIDIA Corp.", "NVDA", 875.00, 2100000000.0, "Semiconductors", 2400000.0, 0.005),
                new Forex("US Dollar / Euro", "EURUSD", 1.08, 0.0, "USD", "EUR", 0.01),
                new Commodity("Gold Ounce", "XAU", 2385.50, 15000000.0, "Ounce", 0.03)
        );

        marketTable.setItems(marketItemsList);
        refreshPortfolioView();
    }

    @FXML
    public void handleBuy(ActionEvent e) {
        // Retrieving the asset selected by the user.
        Asset selectedAsset = marketTable.getSelectionModel().getSelectedItem();

        if (selectedAsset == null) {
            showErrorAlert("Selection Error", "Please select an asset from the market table first.");
            return;
        }

        // B. Can select desired volume of asset to buy!
        TextInputDialog sizeInput = new TextInputDialog("1.0");
        sizeInput.setTitle("Order Placement Matrix");
        sizeInput.setHeaderText("Asset: " + selectedAsset.getName() + " ($" + selectedAsset.getCurrentPrice() + ")");
        sizeInput.setContentText("Enter purchase quantity volume:");

        Optional<String> response = sizeInput.showAndWait();

        if (response.isPresent()) {
            try {
                double targetQuantity = Double.parseDouble(response.get());

                if (targetQuantity <= 0) {
                    showErrorAlert("Execution Mismatch", "Transaction execution size must be positive.");
                    return;
                }

                double expectedCost = selectedAsset.getCurrentPrice() * targetQuantity;

                if (activeTrader.getCashBalance() < expectedCost) {
                    showErrorAlert("Capital Shortage", "Insufficient cash balance available.\nRequired: $"
                            + expectedCost + "\nAvailable: $" + activeTrader.getCashBalance());
                    return;
                }

                // Calling backend Asset Buying method
                activeTrader.buyAsset(selectedAsset, targetQuantity);

                // Updating the portfolio table with updated values!
                refreshPortfolioView();

            } catch (NumberFormatException exception) {
                showErrorAlert("Input Conflict", "Invalid numerical entry parsed into purchase field.");
            }
        }
    }

    @FXML
    public void handleSell(ActionEvent e) {
        // Fetching highlighted holding from the Portfolio Table
        Holding selectedHolding = portfolioTable.getSelectionModel().getSelectedItem();

        if (selectedHolding == null) {
            showErrorAlert("Selection Error", "Please select an active holding from your portfolio table first.");
            return;
        }

        TextInputDialog sizeInput = new TextInputDialog("1.0");
        sizeInput.setTitle("Liquidation Matrix");
        sizeInput.setHeaderText("Asset: " + selectedHolding.getAsset().getName() + " (Owned: " + selectedHolding.getQuantity() + ")");
        sizeInput.setContentText("Enter volume size to liquidate:");

        Optional<String> response = sizeInput.showAndWait();

        if (response.isPresent()) {
            try {
                double liquidateQuantity = Double.parseDouble(response.get());

                if (liquidateQuantity <= 0) {
                    showErrorAlert("Execution Mismatch", "Liquidation size parameter volume must be positive.");
                    return;
                }

                if (liquidateQuantity > selectedHolding.getQuantity()) {
                    showErrorAlert("Inventory Shortage", "You cannot sell more units than you currently own!");
                    return;
                }

                // Calling the backend sellAsset method
                activeTrader.sellAsset(selectedHolding.getAsset().getSymbol(), liquidateQuantity);

                // Update UI with updated values
                refreshPortfolioView();

            } catch (NumberFormatException exception) {
                showErrorAlert("Input Conflict", "Invalid numerical entry parsed into liquidation field.");
            }
        }
    }

    @FXML
    public void handleNextDayButton(ActionEvent e) {
        // Looping through assets and calling fluctuatePrices on each asset polymorphically
        for (Asset asset : marketItemsList) {
            asset.fluctuatePrice();
        }

        marketTable.refresh();
        refreshPortfolioView();
    }

    @FXML
    public void handleExitButton(ActionEvent e) {
        Platform.exit();
        System.exit(0);
    }

    // Helper method to sync values!
    private void refreshPortfolioView() {
        activeTrader.getPortfolio().updateHoldings();

        ObservableList<Holding> currentHoldings = FXCollections.observableArrayList(
                activeTrader.getPortfolio().getHoldings()
        );

        portfolioTable.setItems(currentHoldings);
        portfolioTable.refresh();

        userNameLabel.setText(activeTrader.getUserName() + " | Cash: $" + String.format("%.2f", activeTrader.getCashBalance()));

        if (totalProfitLabel != null) {
            double totalProfit = activeTrader.getPortfolio().calculateTotalProfit();
            if (totalProfit >= 0) {
                totalProfitLabel.setText("Total Profit/Loss: +$" + String.format("%.2f", totalProfit));
                totalProfitLabel.setStyle("-fx-background-color: #FFF5F5; -fx-text-fill: #27ae60; -fx-font-weight: bold;");
            } else {
                totalProfitLabel.setText("Total Profit/Loss: -$" + String.format("%.2f", Math.abs(totalProfit)));
                totalProfitLabel.setStyle("-fx-background-color: #FFF5F5; -fx-text-fill: #e74c3c; -fx-font-weight: bold;");
            }
        }
    }


    // Shows popup Error when called
    private void showErrorAlert(String title, String clearMessage) {
        Alert dialogueWindow = new Alert(AlertType.ERROR);
        dialogueWindow.setTitle(title);
        dialogueWindow.setHeaderText(null);
        dialogueWindow.setContentText(clearMessage);
        dialogueWindow.showAndWait();
    }
}