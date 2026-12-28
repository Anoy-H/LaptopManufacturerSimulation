package com.tycoon.laptopmanufacturersimulation;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;
public class nonGUILaptopManufacturerSimulation {
    public static void main(String[] args)
    {
        DataManager dataManager = new DataManager();
        MarketEngine marketEngine = new MarketEngine();
        System.out.println();
        System.out.println("       Laptop Manufacturer Simulation       ");
        System.out.println("--------------------------------------------");
        dataManager.loadAllData();
        System.out.println("Loaded: " + dataManager.getCpuList().size() + " CPUs | " + dataManager.getMoboList().size() + " MotherBoards | " + dataManager.getRamList().size() + " RAMs | " + dataManager.getStorageList().size() + " Storage | " + dataManager.getGpuList().size() + " GPUs | " + dataManager.getDisplayList().size() + " Display Panels\n");
        boolean running = true;
        try
        {
            Scanner inp = new Scanner(System.in);
            while(running)
            {
                try
                {
                    System.out.println("Menu: ");
                    System.out.println("1. Create New Company");
                    System.out.println("2. Load Saved Company");
                    System.out.println("3. Exit");
                    System.out.print("Choose an Option: ");
                    int startChoice = inp.nextInt();
                    inp.nextLine();

                    switch(startChoice) {
                        case 1:
                            System.out.print("Enter the new company name: ");
                            String companyName = inp.nextLine().trim();
                            if(companyName.isEmpty())
                            {
                                System.out.println("Company name cannot be empty.\n");
                                continue;
                            }
                            CompanyProfile profile = new CompanyProfile(companyName, 500000);
                            System.out.println("\nWelcome to " + profile.getCompanyName() + ".");
                            System.out.println("Starting Balance: " + (long)profile.getBalance() + " BDT | Date: " + profile.getFormattedDateWithTimeLine() + "\n");
                            runGameLoop(inp, dataManager, marketEngine, profile);
                            break;
                        case 2:
                            List<String> savedCompanies = dataManager.getSavedCompanyNames();
                            if(savedCompanies.isEmpty())
                            {
                                System.out.println("No saved companies.\n");
                                continue;
                            }
                            System.out.println("\nSaved Companies:");
                            for(int i = 0; i < savedCompanies.size(); i++)
                            {
                                System.out.println((i + 1) + ". " + savedCompanies.get(i));
                            }
                            System.out.print("Select Company (0 to cancel): ");
                            int select = inp.nextInt();
                            inp.nextLine();
                            if(select >= 1 && select <= savedCompanies.size())
                            {
                                String selectedCompany = savedCompanies.get(select - 1);
                                CompanyProfile loadedProfile = dataManager.loadCompanyProfile(selectedCompany);
                                if(loadedProfile != null)
                                {
                                    System.out.println("\nLoaded " + loadedProfile.getCompanyName() + " successfully.\n");
                                    runGameLoop(inp, dataManager, marketEngine, loadedProfile);
                                }
                                else
                                {
                                    System.out.println("Failed to load save file for " + selectedCompany + ".\n");
                                }
                            }
                            break;
                        case 3:
                            System.out.println("Exiting Simulation.");
                            running = false;
                            break;
                        default:
                            System.out.println("Invalid option. Please try again.\n");
                            break;
                    }
                }
                
                catch(InputMismatchException e)
                {
                    System.out.println(e);
                    inp.nextLine();
                }
            }
            inp.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

    private static void runGameLoop(Scanner inp, DataManager dataManager, MarketEngine marketEngine, CompanyProfile profile)
    {
        boolean inGame = true;
        while(inGame)
        {
            System.out.println("--------------------------------------------------");
            System.out.println("Company: " + profile.getCompanyName() + " | Date: " + profile.getFormattedDateWithTimeLine());
            System.out.println("Balance: " + (long)profile.getBalance() + " BDT | Operating Cost: " + (long)profile.getOperatingCost() + " BDT | RP: " + profile.getResearchPoints() + " | Reputation: " + profile.getBrandReputation());
            System.out.println("Active Models: " + profile.getActiveModels().size() + " | Discontinued: " + profile.getDiscontinuedModels().size());
            System.out.println("--------------------------------------------------");
            System.out.println("1. Launch New Laptop");
            System.out.println("2. Advance 1 Month");
            System.out.println("3. View Active Models");
            System.out.println("4. View Discontinued Models");
            System.out.println("5. Discontinue a Model");
            System.out.println("6. View Sales Reports");
            System.out.println("7. Save Game");
            System.out.println("8. Save & Return to Menu");
            System.out.print("Choose an option: ");
            int choice = inp.nextInt();
            inp.nextLine();
            System.out.println();
            switch(choice) {
                case 1:
                    designAndLaunchLaptop(inp, dataManager, marketEngine, profile);
                    break;
                case 2:
                    String report = marketEngine.simulateMonth(profile);
                    System.out.println(report);
                    if(profile.getBalance() < 0)
                    {
                        System.out.println();
                        System.out.println("GAME OVER: " + profile.getCompanyName() + " has gone bankrupt.");
                        System.out.println();
                        inGame = false;
                    }
                    break;
                case 3:
                    showModelList(profile.getActiveModels(), "Active Models");
                    break;
                case 4:
                    showModelList(profile.getDiscontinuedModels(), "Discontinued Models");
                    break;
                case 5:
                    discontinueModelMenu(inp, profile);
                    break;
                case 6:
                    viewReportsMenu(inp, profile);
                    break;
                case 7:
                    if(dataManager.saveCompanyProfile(profile))
                    {
                        System.out.println("Game saved to Files/Saves/" + profile.getCompanyName() + ".txt\n");
                    }
                    else
                    {
                        System.out.println("Failed to save game.\n");
                    }
                    break;
                case 8:
                    dataManager.saveCompanyProfile(profile);
                    System.out.println("Game saved.\n");
                    inGame = false;
                    break;
                default:
                    System.out.println("Invalid option.\n");
                    break;
            }
        }
    }

    private static void designAndLaunchLaptop(Scanner inp, DataManager dataManager, MarketEngine marketEngine, CompanyProfile profile)
    {
        int currentRP = profile.getResearchPoints();

        System.out.print("Enter new laptop model name: ");
        String modelName = inp.nextLine().trim();
        if(modelName.isEmpty())
        {
            System.out.println("Model name cannot be empty.\n");
            return;
        }

        System.out.println("\nSelect Target Segment:");
        System.out.println("1. Budget");
        System.out.println("2. Office");
        System.out.println("3. Ultrabook");
        System.out.println("4. Gaming");
        System.out.println("5. Creator");
        System.out.println("6. Workstation");
        System.out.print("Choose segment: ");
        int segChoice = inp.nextInt();
        inp.nextLine();

        String segment = "";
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
            return;
        }

        CPU selectedCPU = pickCPU(inp, dataManager.getCpuList(), currentRP);
        if(selectedCPU == null)
        {
            return;
        }
        MotherBoard selectedMotherBoard = pickMotherBoard(inp, dataManager.getMoboList(), currentRP);
        if(selectedMotherBoard == null)
        {
            return;
        }
        RAM selectedRAM = pickRAM(inp, dataManager.getRamList(), currentRP);
        if(selectedRAM == null)
        {
            return;
        }
        Storage selectedStorage1 = pickStorage(inp, dataManager.getStorageList(), currentRP, "Select Primary Storage:");
        if(selectedStorage1 == null)
        {
            return;
        }
        Storage selectedStorage2 = null;
        System.out.print("Add secondary storage? (y/n): ");
        if(inp.nextLine().trim().equalsIgnoreCase("y"))
        {
            selectedStorage2 = pickStorage(inp, dataManager.getStorageList(), currentRP, "Select Secondary Storage:");
            if(selectedStorage2 == null)
            {
                System.out.println("No secondary storage added.");
            }
        }
        GPU selectedGPU = null;
        if(!selectedCPU.getHasIntegratedGraphics())
        {
            System.out.println("This CPU has no iGPU. Select a dedicated GPU.");
            selectedGPU = pickGPU(inp, dataManager.getGpuList(), currentRP);
            if(selectedGPU == null)
            {
                System.out.println("Dedicated GPU is required. Launch cancelled.\n");
                return;
            }
        }
        else
        {
            System.out.print("Add a dedicated GPU? (y/n): ");
            if(inp.nextLine().trim().equalsIgnoreCase("y"))
            {
                selectedGPU = pickGPU(inp, dataManager.getGpuList(), currentRP);
                if(selectedGPU == null)
                {
                    System.out.println("No dedicated GPU added.");
                }
            }
        }
        Display selectedDisplay = pickDisplay(inp, dataManager.getDisplayList(), currentRP);
        if(selectedDisplay == null)
        {
            return;
        }

        System.out.print("Include Backlit Keyboard? (y/n): ");
        boolean hasBacklit = inp.nextLine().trim().equalsIgnoreCase("y");
        LaptopModel newModel = new LaptopModel(modelName, segment, selectedCPU, selectedMotherBoard, selectedRAM, selectedStorage1, selectedStorage2, selectedGPU, selectedDisplay, 0, hasBacklit, profile.getTimeLine());
        if(!newModel.isHardwareValid())
        {
            System.out.println("\nSelected components are not compatible.");
            System.out.println("Check CPU socket, RAM type/capacity, Storage NVMe Gen, and GPU requirement.\n");
            return;
        }

        double manufacCost = newModel.calculateManufacCost();
        System.out.println("\nHardware is compatible.");
        System.out.println("Manufacturing Cost per Unit: " + (long)manufacCost + " BDT");
        System.out.print("Set Retail Selling Price (BDT): ");
        double retailPrice = inp.nextDouble();
        inp.nextLine();
        if(retailPrice <= 0)
        {
            System.out.println("Invalid amount. Launch cancelled.\n");
            return;
        }
        if(retailPrice < manufacCost)
        {
            System.out.println("Retail price cannot be below manufacturing cost (" + (long)manufacCost + " BDT). Launch cancelled.\n");
            return;
        }
        newModel.setRetailSellingPrice(retailPrice);
        double rating = marketEngine.calculateEngineeringRating(newModel);
        System.out.println("\nPREVIEW:");
        System.out.println(newModel.getFormattedSummary());
        System.out.print("Confirm launch? (y/n): ");
        if(inp.nextLine().trim().equalsIgnoreCase("y"))
        {
            profile.addModel(newModel);
            System.out.println("\n" + newModel.getLaptopModelName() + " (Rating: " + rating + ") launched.\n");
        }
        else
        {
            System.out.println("Launch cancelled.\n");
        }
    }

    private static CPU pickCPU(Scanner inp, List<CPU> list, int currentRP)
    {
        List<CPU> unlockedCPUs = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedCPUs.add(list.get(i));
            }
        }
        System.out.println("\nSelect CPU (Unlocked with " + currentRP + " RP):");
        for(int i = 0; i < unlockedCPUs.size(); i++)
        {
            CPU currentCPU = unlockedCPUs.get(i);
            System.out.println((i + 1) + ". " + currentCPU.getComponentName() + " | " + (long)currentCPU.getManufacPrice() + " BDT | " + currentCPU.getCoreCount() + "C " + currentCPU.getBaseClockSpeed() + "GHz | Socket: " + currentCPU.getSocketType() + " | iGPU: " + currentCPU.getHasIntegratedGraphics());
        }
        System.out.print("Choose CPU number (0 to cancel): ");
        int select = inp.nextInt();
        inp.nextLine();
        if(select >= 1 && select <= unlockedCPUs.size())
        {
            return unlockedCPUs.get(select - 1);
        }
        return null;
    }

    private static MotherBoard pickMotherBoard(Scanner inp, List<MotherBoard> list, int currentRP)
    {
        List<MotherBoard> unlockedMotherBoards = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedMotherBoards.add(list.get(i));
            }
        }
        System.out.println("\nSelect MotherBoard (Unlocked with " + currentRP + " RP):");
        for(int i = 0; i < unlockedMotherBoards.size(); i++)
        {
            MotherBoard currentMotherBoard = unlockedMotherBoards.get(i);
            System.out.println((i + 1) + ". " + currentMotherBoard.getComponentName() + " | " + (long)currentMotherBoard.getManufacPrice() + " BDT | Socket: " + currentMotherBoard.getSocketType() + " | RAM: " + currentMotherBoard.getSupportedRAMType() + " (Max " + currentMotherBoard.getMaxRAMCapacityGB() + "GB) | NVMe Gen: " + currentMotherBoard.getSupportedNVMEGenM());
        }
        System.out.print("Choose MotherBoard number (0 to cancel): ");
        int select = inp.nextInt();
        inp.nextLine();
        if(select >= 1 && select <= unlockedMotherBoards.size())
        {
            return unlockedMotherBoards.get(select - 1);
        }
        return null;
    }

    private static RAM pickRAM(Scanner inp, List<RAM> list, int currentRP)
    {
        List<RAM> unlockedRAMs = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedRAMs.add(list.get(i));
            }
        }
        System.out.println("\nSelect RAM (Unlocked with " + currentRP + " RP):");
        for(int i = 0; i < unlockedRAMs.size(); i++)
        {
            RAM currentRAM = unlockedRAMs.get(i);
            System.out.println((i + 1) + ". " + currentRAM.getComponentName() + " | " + (long)currentRAM.getManufacPrice() + " BDT | " + currentRAM.getRamType() + " | " + currentRAM.getRamCapacityGB() + "GB | " + currentRAM.getRamSpeedMHz() + "MHz");
        }
        System.out.print("Choose RAM number (0 to cancel): ");
        int select = inp.nextInt();
        inp.nextLine();
        if(select >= 1 && select <= unlockedRAMs.size())
        {
            return unlockedRAMs.get(select - 1);
        }
        return null;
    }

    private static Storage pickStorage(Scanner inp, List<Storage> list, int currentRP, String title)
    {
        List<Storage> unlockedStorages = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedStorages.add(list.get(i));
            }
        }
        System.out.println("\n" + title + " (Unlocked with " + currentRP + " RP):");
        for(int i = 0; i < unlockedStorages.size(); i++)
        {
            Storage currentStorage = unlockedStorages.get(i);
            System.out.println((i + 1) + ". " + currentStorage.getComponentName() + " | " + (long)currentStorage.getManufacPrice() + " BDT | " + currentStorage.getStorageType() + " | " + currentStorage.getCapacityGB() + "GB");
        }
        System.out.print("Choose Storage number (0 to cancel): ");
        int select = inp.nextInt();
        inp.nextLine();
        if(select >= 1 && select <= unlockedStorages.size())
        {
            return unlockedStorages.get(select - 1);
        }
        return null;
    }

    private static GPU pickGPU(Scanner inp, List<GPU> list, int currentRP)
    {
        List<GPU> unlockedGPUs = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedGPUs.add(list.get(i));
            }
        }
        System.out.println("\nSelect GPU (Unlocked with " + currentRP + " RP):");
        for(int i = 0; i < unlockedGPUs.size(); i++)
        {
            GPU currentGPU = unlockedGPUs.get(i);
            System.out.println((i + 1) + ". " + currentGPU.getComponentName() + " | " + (long)currentGPU.getManufacPrice() + " BDT | " + currentGPU.getVramCapacityGB() + "GB VRAM | Score: " + currentGPU.getGraphicsBenchmark());
        }
        System.out.print("Choose GPU number (0 to cancel): ");
        int select = inp.nextInt();
        inp.nextLine();
        if(select >= 1 && select <= unlockedGPUs.size())
        {
            return unlockedGPUs.get(select - 1);
        }
        return null;
    }

    private static Display pickDisplay(Scanner inp, List<Display> list, int currentRP)
    {
        List<Display> unlockedDisplays = new ArrayList<>();
        for(int i = 0; i < list.size(); i++)
        {
            if(list.get(i).getRpRequired() <= currentRP)
            {
                unlockedDisplays.add(list.get(i));
            }
        }
        System.out.println("\nSelect Display (Unlocked with " + currentRP + " RP):");
        for(int i = 0; i < unlockedDisplays.size(); i++)
        {
            Display currentDisplay = unlockedDisplays.get(i);
            System.out.println((i + 1) + ". " + currentDisplay.getComponentName() + " | " + (long)currentDisplay.getManufacPrice() + " BDT | " + currentDisplay.getScreenSizeInches() + "\" " + currentDisplay.getScreenResolution() + " " + currentDisplay.getRefreshRateHz() + "Hz " + currentDisplay.getPanelType());
        }
        System.out.print("Choose Display number (0 to cancel): ");
        int select = inp.nextInt();
        inp.nextLine();
        if(select >= 1 && select <= unlockedDisplays.size())
        {
            return unlockedDisplays.get(select - 1);
        }
        return null;
    }

    private static void showModelList(List<LaptopModel> models, String title)
    {
        System.out.println(title + ":");
        if(models.isEmpty())
        {
            System.out.println("None.\n");
            return;
        }
        for(int i = 0; i < models.size(); i++)
        {
            System.out.println((i + 1) + ". " + models.get(i).getFormattedSummary());
            System.out.println();
        }
    }

    private static void discontinueModelMenu(Scanner inp, CompanyProfile profile)
    {
        List<LaptopModel> activeModels = profile.getActiveModels();
        if(activeModels.isEmpty())
        {
            System.out.println("No active model to discontinue.\n");
            return;
        }
        System.out.println("Active Models:");
        for(int i = 0; i < activeModels.size(); i++)
        {
            System.out.println((i + 1) + ". " + activeModels.get(i).getLaptopModelName());
        }
        System.out.print("Select model to discontinue (0 to cancel): ");
        int select = inp.nextInt();
        inp.nextLine();
        if(select >= 1 && select <= activeModels.size())
        {
            String modelName = activeModels.get(select - 1).getLaptopModelName();
            profile.discontinueModel(modelName);
            System.out.println(modelName + " has been discontinued.\n");
        }
    }

    private static void viewReportsMenu(Scanner inp, CompanyProfile profile)
    {
        System.out.println("1. Last Monthly Sales Report");
        System.out.println("2. Current Yearly Sales Report");
        System.out.println("3. Lifetime Sales Report");
        System.out.print("Choose report: ");
        int select = inp.nextInt();
        inp.nextLine();
        System.out.println();

        if(select == 1)
        {
            System.out.println(profile.getLastMonthlyReport());
        }
        else if(select == 2)
        {
            System.out.println(profile.getYearlySalesReport());
        }
        else if(select == 3)
        {
            System.out.println(profile.getLifetimeSalesReport());
        }
        else
        {
            System.out.println("Invalid option.\n");
        }
    }
    
}