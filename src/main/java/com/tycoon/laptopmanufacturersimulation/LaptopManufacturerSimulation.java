package com.tycoon.laptopmanufacturersimulation;

import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class LaptopManufacturerSimulation extends JFrame {
    private JLabel title;
    private JTextArea screen;
    private JPanel bottom;
    private JPanel startPanel;
    private JPanel gamePanel;
    private JTextField box;
    private JButton send;

    private String stage = "start";
    
    private DataManager dataManager;
    private MarketEngine marketEngine;
    private CompanyProfile profile;
    private List<String> savedCompanies;
    private List<LaptopModel> activeModels;
    private List<CPU> unlockedCPUs;
    private List<MotherBoard> unlockedMotherBoards;
    private List<RAM> unlockedRAMs;
    private List<Storage> unlockedStorages;
    private List<GPU> unlockedGPUs;
    private List<Display> unlockedDisplays;

    private String modelName;
    private String segment;
    private CPU selectedCPU;
    private MotherBoard selectedMotherBoard;
    private RAM selectedRAM;
    private Storage selectedStorage1;
    private Storage selectedStorage2;
    private GPU selectedGPU;
    private Display selectedDisplay;
    private boolean hasBacklit;
    private LaptopModel newModel;
    private double rating;
    public LaptopManufacturerSimulation()
    {
        dataManager = new DataManager();
        marketEngine = new MarketEngine();

        setTitle("Laptop Manufacturer Simulation");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));
        title = new JLabel("Laptop Manufacturer Simulation", SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        screen = new JTextArea();
        screen.setEditable(false);
        screen.setLineWrap(true);
        screen.setWrapStyleWord(true);
        add(new JScrollPane(screen), BorderLayout.CENTER);

        bottom = new JPanel(new BorderLayout(5, 5));

        startPanel = makeStartButtons();
        gamePanel = makeGameButtons();
        bottom.add(startPanel, BorderLayout.NORTH);

        JPanel inputRow = new JPanel(new BorderLayout(5, 0));
        box = new JTextField();
        send = new JButton("Send");
        inputRow.add(box, BorderLayout.CENTER);
        inputRow.add(send, BorderLayout.EAST);
        bottom.add(inputRow, BorderLayout.SOUTH);

        add(bottom, BorderLayout.SOUTH);
        ActionListener onSend = new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                String text = box.getText();
                box.setText("");
                appendOutput(text + "\n");
                handleInput(text);
            }
        };
        box.addActionListener(onSend);
        send.addActionListener(onSend);

        dataManager.loadAllData();
        String loadedMsg = "Loaded: " + dataManager.getCpuList().size() + " CPUs | " + dataManager.getMoboList().size() + " MotherBoards | " + dataManager.getRamList().size() + " RAMs | " + dataManager.getStorageList().size() + " Storage | " + dataManager.getGpuList().size() + " GPUs | " + dataManager.getDisplayList().size() + " Display Panels\n";
        System.out.println(loadedMsg);
        appendOutput(loadedMsg + "\n");
        showStartMenu();
    }

    public static void main(String[] args)
    {
        LaptopManufacturerSimulation game = new LaptopManufacturerSimulation();
        game.setVisible(true);
    }
    private void handleInput(String rawText)
    {
        String text = rawText.trim();

        if(stage.equals("start"))
        {
            handleStartChoice(text);
        }
        else if(stage.equals("createName"))
        {
            if(text.isEmpty())
            {
                System.out.println("Company name cannot be empty.\n");
                appendOutput("Company name cannot be empty.\n\n");
                stage = "start";
                return;
            }
            profile = new CompanyProfile(text, 500000);
            System.out.println("\nWelcome to " + profile.getCompanyName() + ".");
            appendOutput("\nWelcome to " + profile.getCompanyName() + ".\n");
            String startInfo = "Starting Balance: " + (long)profile.getBalance() + " BDT | Date: " + profile.getFormattedDateWithTimeLine() + "\n";
            System.out.println(startInfo);
            appendOutput(startInfo + "\n");
            enterGameMenu();
        }
        else if(stage.equals("loadSelect"))
        {
            int select = parseInt(text);
            if(select >= 1 && select <= savedCompanies.size())
            {
                String selectedCompany = savedCompanies.get(select - 1);
                CompanyProfile loadedProfile = dataManager.loadCompanyProfile(selectedCompany);
                if(loadedProfile != null)
                {
                    profile = loadedProfile;
                    System.out.println("\nLoaded " + profile.getCompanyName() + " successfully.\n");
                    appendOutput("\nLoaded " + profile.getCompanyName() + " successfully.\n\n");
                    enterGameMenu();
                }
                else
                {
                    System.out.println("Failed to load save file for " + selectedCompany + ".\n");
                    appendOutput("Failed to load save file for " + selectedCompany + ".\n\n");
                    stage = "start";
                }
            }
            else
            {
                stage = "start";
            }
        }
        else if(stage.equals("game"))
        {
            handleGameChoice(text);
        }
        else if(stage.equals("modelName"))
        {
            if(text.isEmpty())
            {
                System.out.println("Model name cannot be empty.\n");
                appendOutput("Model name cannot be empty.\n\n");
                enterGameMenu();
                return;
            }
            modelName = text;
            selectedCPU = null;
            selectedMotherBoard = null;
            selectedRAM = null;
            selectedStorage1 = null;
            selectedStorage2 = null;
            selectedGPU = null;
            selectedDisplay = null;
            System.out.println("\nSelect Target Segment:");
            appendOutput("\nSelect Target Segment:\n");
            System.out.println("1. Budget");
            appendOutput("1. Budget\n");
            System.out.println("2. Office");
            appendOutput("2. Office\n");
            System.out.println("3. Ultrabook");
            appendOutput("3. Ultrabook\n");
            System.out.println("4. Gaming");
            appendOutput("4. Gaming\n");
            System.out.println("5. Creator");
            appendOutput("5. Creator\n");
            System.out.println("6. Workstation");
            appendOutput("6. Workstation\n");
            System.out.print("Choose segment: ");
            appendOutput("Choose segment: ");
            stage = "modelSegment";
        }
        else if(stage.equals("modelSegment"))
        {
            int segChoice = parseInt(text);
            if(segChoice == 1)
            {
                segment = "Budget";
            }
            else if(segChoice == 2)
            {
                segment = "Office";
            }
            else if(segChoice == 3)
            {
                segment = "Ultrabook";
            }
            else if(segChoice == 4)
            {
                segment = "Gaming";
            }
            else if(segChoice == 5)
            {
                segment = "Creator";
            }
            else if(segChoice == 6)
            {
                segment = "Workstation";
            }
            else
            {
                System.out.println("Invalid segment. Launch cancelled.\n");
                appendOutput("Invalid segment. Launch cancelled.\n\n");
                enterGameMenu();
                return;
            }
            showCPUPicker();
        }
        else if(stage.equals("pickCPU"))
        {
            int select = parseInt(text);
            if(select >= 1 && select <= unlockedCPUs.size())
            {
                selectedCPU = unlockedCPUs.get(select - 1);
                showMotherBoardPicker();
            }
            else
            {
                enterGameMenu();
            }
        }
        else if(stage.equals("pickMobo"))
        {
            int select = parseInt(text);
            if(select >= 1 && select <= unlockedMotherBoards.size())
            {
                selectedMotherBoard = unlockedMotherBoards.get(select - 1);
                showRAMPicker();
            }
            else
            {
                enterGameMenu();
            }
        }
        else if(stage.equals("pickRAM"))
        {
            int select = parseInt(text);
            if(select >= 1 && select <= unlockedRAMs.size())
            {
                selectedRAM = unlockedRAMs.get(select - 1);
                showStoragePicker("Select Primary Storage:", "pickStorage1");
            }
            else
            {
                enterGameMenu();
            }
        }
        else if(stage.equals("pickStorage1"))
        {
            int select = parseInt(text);
            if(select >= 1 && select <= unlockedStorages.size())
            {
                selectedStorage1 = unlockedStorages.get(select - 1);
                System.out.print("Add secondary storage? (y/n): ");
                appendOutput("Add secondary storage? (y/n): ");
                stage = "askStorage2";
            }
            else
            {
                enterGameMenu();
            }
        }
        else if(stage.equals("askStorage2"))
        {
            if(text.equalsIgnoreCase("y"))
            {
                showStoragePicker("Select Secondary Storage:", "pickStorage2");
            }
            else
            {
                askOrPickGPU();
            }
        }
        else if(stage.equals("pickStorage2"))
        {
            int select = parseInt(text);
            if(select >= 1 && select <= unlockedStorages.size())
            {
                selectedStorage2 = unlockedStorages.get(select - 1);
            }
            else
            {
                System.out.println("No secondary storage added.");
                appendOutput("No secondary storage added.\n");
            }
            askOrPickGPU();
        }
        else if(stage.equals("askGPU"))
        {
            if(text.equalsIgnoreCase("y"))
            {
                showGPUPicker();
            }
            else
            {
                showDisplayPicker();
            }
        }
        else if(stage.equals("pickGPU"))
        {
            int select = parseInt(text);
            if(select >= 1 && select <= unlockedGPUs.size())
            {
                selectedGPU = unlockedGPUs.get(select - 1);
                showDisplayPicker();
            }
            else if(!selectedCPU.getHasIntegratedGraphics())
            {
                System.out.println("Dedicated GPU is required. Launch cancelled.\n");
                appendOutput("Dedicated GPU is required. Launch cancelled.\n\n");
                enterGameMenu();
            }
            else
            {
                System.out.println("No dedicated GPU added.");
                appendOutput("No dedicated GPU added.\n");
                showDisplayPicker();
            }
        }
        else if(stage.equals("pickDisplay"))
        {
            int select = parseInt(text);
            if(select >= 1 && select <= unlockedDisplays.size())
            {
                selectedDisplay = unlockedDisplays.get(select - 1);
                System.out.print("Include Backlit Keyboard? (y/n): ");
                appendOutput("Include Backlit Keyboard? (y/n): ");
                stage = "askBacklit";
            }
            else
            {
                enterGameMenu();
            }
        }
        else if(stage.equals("askBacklit"))
        {
            hasBacklit = text.equalsIgnoreCase("y");
            newModel = new LaptopModel(modelName, segment, selectedCPU, selectedMotherBoard, selectedRAM, selectedStorage1, selectedStorage2, selectedGPU, selectedDisplay, 0, hasBacklit, profile.getTimeLine());
            if(!newModel.isHardwareValid())
            {
                System.out.println("\nSelected components are not compatible.");
                appendOutput("\nSelected components are not compatible.\n");
                System.out.println("Check CPU socket, RAM type/capacity, Storage NVMe Gen, and GPU requirement.\n");
                appendOutput("Check CPU socket, RAM type/capacity, Storage NVMe Gen, and GPU requirement.\n\n");
                enterGameMenu();
                return;
            }
            double manufacCost = newModel.calculateManufacCost();
            System.out.println("\nHardware is compatible.");
            appendOutput("\nHardware is compatible.\n");
            System.out.println("Manufacturing Cost per Unit: " + (long)manufacCost + " BDT");
            appendOutput("Manufacturing Cost per Unit: " + (long)manufacCost + " BDT\n");
            System.out.print("Set Retail Selling Price (BDT): ");
            appendOutput("Set Retail Selling Price (BDT): ");
            stage = "setPrice";
        }
        else if(stage.equals("setPrice"))
        {
            double retailPrice = parseDouble(text);
            double manufacCost = newModel.calculateManufacCost();
            if(retailPrice <= 0)
            {
                System.out.println("Invalid amount. Launch cancelled.\n");
                appendOutput("Invalid amount. Launch cancelled.\n\n");
                enterGameMenu();
                return;
            }
            if(retailPrice < manufacCost)
            {
                System.out.println("Retail price cannot be below manufacturing cost (" + (long)manufacCost + " BDT). Launch cancelled.\n");
                appendOutput("Retail price cannot be below manufacturing cost (" + (long)manufacCost + " BDT). Launch cancelled.\n\n");
                enterGameMenu();
                return;
            }
            newModel.setRetailSellingPrice(retailPrice);
            rating = marketEngine.calculateEngineeringRating(newModel);
            System.out.println("\nPREVIEW:");
            appendOutput("\nPREVIEW:\n");
            System.out.println(newModel.getFormattedSummary());
            appendOutput(newModel.getFormattedSummary() + "\n");
            System.out.print("Confirm launch? (y/n): ");
            appendOutput("Confirm launch? (y/n): ");
            stage = "confirmLaunch";
        }
        else if(stage.equals("confirmLaunch"))
        {
            if(text.equalsIgnoreCase("y"))
            {
                profile.addModel(newModel);
                System.out.println("\n" + newModel.getLaptopModelName() + " (Rating: " + rating + ") launched.\n");
                appendOutput("\n" + newModel.getLaptopModelName() + " (Rating: " + rating + ") launched.\n\n");
            }
            else
            {
                System.out.println("Launch cancelled.\n");
                appendOutput("Launch cancelled.\n\n");
            }
            enterGameMenu();
        }
        else if(stage.equals("discontinue"))
        {
            int select = parseInt(text);
            if(select >= 1 && select <= activeModels.size())
            {
                String name = activeModels.get(select - 1).getLaptopModelName();
                profile.discontinueModel(name);
                System.out.println(name + " has been discontinued.\n");
                appendOutput(name + " has been discontinued.\n\n");
            }
            enterGameMenu();
        }
        else if(stage.equals("reports"))
        {
            int select = parseInt(text);
            System.out.println("");
            appendOutput("\n");
            if(select == 1)
            {
                System.out.println(profile.getLastMonthlyReport());
                appendOutput(profile.getLastMonthlyReport() + "\n");
            }
            else if(select == 2)
            {
                System.out.println(profile.getYearlySalesReport());
                appendOutput(profile.getYearlySalesReport() + "\n");
            }
            else if(select == 3)
            {
                System.out.println(profile.getLifetimeSalesReport());
                appendOutput(profile.getLifetimeSalesReport() + "\n");
            }
            else
            {
                System.out.println("Invalid option.\n");
                appendOutput("Invalid option.\n\n");
            }
            enterGameMenu();
        }
    }

    private void handleStartChoice(String text)
    {
        int startChoice = parseInt(text);
        switch(startChoice) {
            case 1:
                System.out.print("Enter the new company name: ");
                appendOutput("Enter the new company name: ");
                stage = "createName";
                break;
            case 2:
                savedCompanies = dataManager.getSavedCompanyNames();
                if(savedCompanies.isEmpty())
                {
                    System.out.println("No saved companies.\n");
                    appendOutput("No saved companies.\n\n");
                    return;
                }
                System.out.println("\nSaved Companies:");
                appendOutput("\nSaved Companies:\n");
                for(int i = 0; i < savedCompanies.size(); i++)
                {
                    String line = (i + 1) + ". " + savedCompanies.get(i);
                    System.out.println(line);
                    appendOutput(line + "\n");
                }
                System.out.print("Select Company (0 to cancel): ");
                appendOutput("Select Company (0 to cancel): ");
                stage = "loadSelect";
                break;
            case 3:
                System.out.println("Exiting Simulation.");
                appendOutput("Exiting Simulation.\n");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option. Please try again.\n");
                appendOutput("Invalid option. Please try again.\n\n");
                break;
        }
    }

    private void handleGameChoice(String text)
    {
        int choice = parseInt(text);
        System.out.println("");
        appendOutput("\n");
        switch(choice) {
            case 1:
                System.out.print("Enter new laptop model name: ");
                appendOutput("Enter new laptop model name: ");
                stage = "modelName";
                break;
            case 2:
                String report = marketEngine.simulateMonth(profile);
                System.out.println(report);
                appendOutput(report + "\n");
                updateStatusBar(profile);
                if(profile.getBalance() < 0)
                {
                    System.out.println("");
                    appendOutput("\n");
                    System.out.println("GAME OVER: " + profile.getCompanyName() + " has gone bankrupt.");
                    appendOutput("GAME OVER: " + profile.getCompanyName() + " has gone bankrupt.\n");
                    System.out.println("");
                    appendOutput("\n");
                    profile = null;
                    stage = "start";
                    showStartMenu();
                }
                break;
            case 3:
                showModelList(profile.getActiveModels(), "Active Models");
                break;
            case 4:
                showModelList(profile.getDiscontinuedModels(), "Discontinued Models");
                break;
            case 5:
                activeModels = profile.getActiveModels();
                if(activeModels.isEmpty())
                {
                    System.out.println("No active model to discontinue.\n");
                    appendOutput("No active model to discontinue.\n\n");
                    return;
                }
                System.out.println("Active Models:");
                appendOutput("Active Models:\n");
                for(int i = 0; i < activeModels.size(); i++)
                {
                    String line = (i + 1) + ". " + activeModels.get(i).getLaptopModelName();
                    System.out.println(line);
                    appendOutput(line + "\n");
                }
                System.out.print("Select model to discontinue (0 to cancel): ");
                appendOutput("Select model to discontinue (0 to cancel): ");
                stage = "discontinue";
                break;
            case 6:
                System.out.println("1. Last Monthly Sales Report");
                appendOutput("1. Last Monthly Sales Report\n");
                System.out.println("2. Current Yearly Sales Report");
                appendOutput("2. Current Yearly Sales Report\n");
                System.out.println("3. Lifetime Sales Report");
                appendOutput("3. Lifetime Sales Report\n");
                System.out.print("Choose report: ");
                appendOutput("Choose report: ");
                stage = "reports";
                break;
            case 7:
                if(dataManager.saveCompanyProfile(profile))
                {
                    System.out.println("Game saved to Files/Saves/" + profile.getCompanyName() + ".txt\n");
                    appendOutput("Game saved to Files/Saves/" + profile.getCompanyName() + ".txt\n\n");
                }
                else
                {
                    System.out.println("Failed to save game.\n");
                    appendOutput("Failed to save game.\n\n");
                }
                break;
            case 8:
                dataManager.saveCompanyProfile(profile);
                System.out.println("Game saved.\n");
                appendOutput("Game saved.\n\n");
                profile = null;
                stage = "start";
                showStartMenu();
                break;
            default:
                System.out.println("Invalid option.\n");
                appendOutput("Invalid option.\n\n");
                break;
        }
    }
    private void showCPUPicker()
    {
        int currentRP = profile.getResearchPoints();
        List<CPU> list = dataManager.getCpuList();
        unlockedCPUs = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedCPUs.add(list.get(i));
            }
        }
        System.out.println("\nSelect CPU (Unlocked with " + currentRP + " RP):");
        appendOutput("\nSelect CPU (Unlocked with " + currentRP + " RP):\n");
        for(int i = 0; i < unlockedCPUs.size(); i++)
        {
            CPU currentCPU = unlockedCPUs.get(i);
            String line = (i + 1) + ". " + currentCPU.getComponentName() + " | " + (long)currentCPU.getManufacPrice() + " BDT | " + currentCPU.getCoreCount() + "C " + currentCPU.getBaseClockSpeed() + "GHz | Socket: " + currentCPU.getSocketType() + " | iGPU: " + currentCPU.getHasIntegratedGraphics();
            System.out.println(line);
            appendOutput(line + "\n");
        }
        System.out.print("Choose CPU number (0 to cancel): ");
        appendOutput("Choose CPU number (0 to cancel): ");
        stage = "pickCPU";
    }

    private void showMotherBoardPicker()
    {
        int currentRP = profile.getResearchPoints();
        List<MotherBoard> list = dataManager.getMoboList();
        unlockedMotherBoards = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedMotherBoards.add(list.get(i));
            }
        }
        System.out.println("\nSelect MotherBoard (Unlocked with " + currentRP + " RP):");
        appendOutput("\nSelect MotherBoard (Unlocked with " + currentRP + " RP):\n");
        for(int i = 0; i < unlockedMotherBoards.size(); i++)
        {
            MotherBoard currentMotherBoard = unlockedMotherBoards.get(i);
            String line = (i + 1) + ". " + currentMotherBoard.getComponentName() + " | " + (long)currentMotherBoard.getManufacPrice() + " BDT | Socket: " + currentMotherBoard.getSocketType() + " | RAM: " + currentMotherBoard.getSupportedRAMType() + " (Max " + currentMotherBoard.getMaxRAMCapacityGB() + "GB) | NVMe Gen: " + currentMotherBoard.getSupportedNVMEGenM();
            System.out.println(line);
            appendOutput(line + "\n");
        }
        System.out.print("Choose MotherBoard number (0 to cancel): ");
        appendOutput("Choose MotherBoard number (0 to cancel): ");
        stage = "pickMobo";
    }

    private void showRAMPicker()
    {
        int currentRP = profile.getResearchPoints();
        List<RAM> list = dataManager.getRamList();
        unlockedRAMs = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedRAMs.add(list.get(i));
            }
        }
        System.out.println("\nSelect RAM (Unlocked with " + currentRP + " RP):");
        appendOutput("\nSelect RAM (Unlocked with " + currentRP + " RP):\n");
        for(int i = 0; i < unlockedRAMs.size(); i++)
        {
            RAM currentRAM = unlockedRAMs.get(i);
            String line = (i + 1) + ". " + currentRAM.getComponentName() + " | " + (long)currentRAM.getManufacPrice() + " BDT | " + currentRAM.getRamType() + " | " + currentRAM.getRamCapacityGB() + "GB | " + currentRAM.getRamSpeedMHz() + "MHz";
            System.out.println(line);
            appendOutput(line + "\n");
        }
        System.out.print("Choose RAM number (0 to cancel): ");
        appendOutput("Choose RAM number (0 to cancel): ");
        stage = "pickRAM";
    }

    private void showStoragePicker(String pickerTitle, String nextStage)
    {
        int currentRP = profile.getResearchPoints();
        List<Storage> list = dataManager.getStorageList();
        unlockedStorages = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedStorages.add(list.get(i));
            }
        }
        System.out.println("\n" + pickerTitle + " (Unlocked with " + currentRP + " RP):");
        appendOutput("\n" + pickerTitle + " (Unlocked with " + currentRP + " RP):\n");
        for(int i = 0; i < unlockedStorages.size(); i++)
        {
            Storage currentStorage = unlockedStorages.get(i);
            String line = (i + 1) + ". " + currentStorage.getComponentName() + " | " + (long)currentStorage.getManufacPrice() + " BDT | " + currentStorage.getStorageType() + " | " + currentStorage.getCapacityGB() + "GB";
            System.out.println(line);
            appendOutput(line + "\n");
        }
        System.out.print("Choose Storage number (0 to cancel): ");
        appendOutput("Choose Storage number (0 to cancel): ");
        stage = nextStage;
    }

    private void askOrPickGPU()
    {
        if(!selectedCPU.getHasIntegratedGraphics())
        {
            System.out.println("This CPU has no iGPU. Select a dedicated GPU.");
            appendOutput("This CPU has no iGPU. Select a dedicated GPU.\n");
            showGPUPicker();
        }
        else
        {
            System.out.print("Add a dedicated GPU? (y/n): ");
            appendOutput("Add a dedicated GPU? (y/n): ");
            stage = "askGPU";
        }
    }

    private void showGPUPicker()
    {
        int currentRP = profile.getResearchPoints();
        List<GPU> list = dataManager.getGpuList();
        unlockedGPUs = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedGPUs.add(list.get(i));
            }
        }
        System.out.println("\nSelect GPU (Unlocked with " + currentRP + " RP):");
        appendOutput("\nSelect GPU (Unlocked with " + currentRP + " RP):\n");
        for(int i = 0; i < unlockedGPUs.size(); i++)
        {
            GPU currentGPU = unlockedGPUs.get(i);
            String line = (i + 1) + ". " + currentGPU.getComponentName() + " | " + (long)currentGPU.getManufacPrice() + " BDT | " + currentGPU.getVramCapacityGB() + "GB VRAM | Score: " + currentGPU.getGraphicsBenchmark();
            System.out.println(line);
            appendOutput(line + "\n");
        }
        System.out.print("Choose GPU number (0 to cancel): ");
        appendOutput("Choose GPU number (0 to cancel): ");
        stage = "pickGPU";
    }

    private void showDisplayPicker()
    {
        int currentRP = profile.getResearchPoints();
        List<Display> list = dataManager.getDisplayList();
        unlockedDisplays = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedDisplays.add(list.get(i));
            }
        }
        System.out.println("\nSelect Display (Unlocked with " + currentRP + " RP):");
        appendOutput("\nSelect Display (Unlocked with " + currentRP + " RP):\n");
        for(int i = 0; i < unlockedDisplays.size(); i++)
        {
            Display currentDisplay = unlockedDisplays.get(i);
            String line = (i + 1) + ". " + currentDisplay.getComponentName() + " | " + (long)currentDisplay.getManufacPrice() + " BDT | " + currentDisplay.getScreenSizeInches() + "\" " + currentDisplay.getScreenResolution() + " " + currentDisplay.getRefreshRateHz() + "Hz " + currentDisplay.getPanelType();
            System.out.println(line);
            appendOutput(line + "\n");
        }
        System.out.print("Choose Display number (0 to cancel): ");
        appendOutput("Choose Display number (0 to cancel): ");
        stage = "pickDisplay";
    }
    private void showModelList(List<LaptopModel> models, String listTitle)
    {
        System.out.println(listTitle + ":");
        appendOutput(listTitle + ":\n");
        if(models.isEmpty())
        {
            System.out.println("None.\n");
            appendOutput("None.\n\n");
            return;
        }
        for(int i = 0; i < models.size(); i++)
        {
            String line = (i + 1) + ". " + models.get(i).getFormattedSummary();
            System.out.println(line);
            appendOutput(line + "\n");
            System.out.println("");
            appendOutput("\n");
        }
    }

    private int parseInt(String text)
    {
        try
        {
            return Integer.parseInt(text);
        }
        catch(Exception e)
        {
            return 0;
        }
    }

    private double parseDouble(String text)
    {
        try
        {
            return Double.parseDouble(text);
        }
        catch(Exception e)
        {
            return 0;
        }
    }

    private void enterGameMenu()
    {
        stage = "game";
        updateStatusBar(profile);
        showGameMenu();
    }

    private JPanel makeStartButtons()
    {
        JPanel p = new JPanel(new FlowLayout());
        p.add(createBttn("Create New Company", "1"));
        p.add(createBttn("Load Saved Company", "2"));
        p.add(createBttn("Exit", "3"));
        return p;
    }

    private JPanel makeGameButtons()
    {
        JPanel p = new JPanel(new GridLayout(2, 4, 5, 5));
        p.add(createBttn("Launch New Laptop", "1"));
        p.add(createBttn("Advance 1 Month", "2"));
        p.add(createBttn("View Active Models", "3"));
        p.add(createBttn("View Discontinued", "4"));
        p.add(createBttn("Discontinue Model", "5"));
        p.add(createBttn("View Sales Reports", "6"));
        p.add(createBttn("Save Game", "7"));
        p.add(createBttn("Save & Return", "8"));
        return p;
    }

    private JButton createBttn(String text, String value)
    {
        JButton b = new JButton(text);
        b.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                handleInput(value);
            }
        });
        return b;
    }

    public void appendOutput(String text)
    {
        screen.append(text);
        screen.setCaretPosition(screen.getDocument().getLength());
    }
    public void showStartMenu()
    {
        title.setText("Laptop Manufacturer Simulation");
        bottom.remove(gamePanel);
        bottom.add(startPanel, BorderLayout.NORTH);
        bottom.revalidate();
        bottom.repaint();
    }

    public void showGameMenu()
    {
        bottom.remove(startPanel);
        bottom.add(gamePanel, BorderLayout.NORTH);
        bottom.revalidate();
        bottom.repaint();
    }
    public void updateStatusBar(CompanyProfile profile)
    {
        title.setText(profile.getCompanyName() + " | " + profile.getFormattedDateWithTimeLine() + " | Balance: " + (long)profile.getBalance() + " BDT | Operating Cost: " + (long)profile.getOperatingCost() + " BDT | RP: " + profile.getResearchPoints() + " | Rep: " + profile.getBrandReputation() + " | Active: " + profile.getActiveModels().size() + " | Discontinued: " + profile.getDiscontinuedModels().size());
    }
}