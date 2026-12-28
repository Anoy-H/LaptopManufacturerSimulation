package com.tycoon.laptopmanufacturersimulation;

import java.util.Scanner;
import java.io.File;
import java.util.Formatter;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
public class DataManager {
    private List<CPU> cpuList;
    private List<MotherBoard> moboList;
    private List<RAM> ramList;
    private List<Storage> storageList;
    private List<GPU> gpuList;
    private List<Display> displayList;
    private String dFolderPath = "Files";
    private String saveFolderPath = "Files/Saves/";
    public DataManager()
    {
        this.cpuList = new ArrayList<>();
        this.moboList = new ArrayList<>();
        this.ramList = new ArrayList<>();
        this.storageList = new ArrayList<>();
        this.gpuList = new ArrayList<>();
        this.displayList = new ArrayList<>();
    }
    public void loadAllData()
    {
        loadCPUs(dFolderPath + "/CPU.txt");
        loadMotherBoards(dFolderPath + "/MotherBoard.txt");
        loadRAMs(dFolderPath + "/RAM.txt");
        loadStorage(dFolderPath + "/Storage.txt");
        loadGPUs(dFolderPath + "/GPU.txt");
        loadDisplays(dFolderPath + "/Display.txt");
    }
    private void loadCPUs(String filePath)
    {
        this.cpuList.clear();
        try
        {
            File file = new File(filePath);
            Scanner inp = new Scanner(file);
            while(inp.hasNextLine())
            {
                String line = inp.nextLine().trim();
                if(line.isEmpty())
                {
                    continue;
                }
                String[] words = line.split("\\|");
                if(words.length >= 8)
                {
                    String id = words[0].trim();
                    String name = words[1].trim();
                    double price = Double.parseDouble(words[2].trim());
                    int requiredRP = Integer.parseInt(words[3].trim());
                    double clockGHz = Double.parseDouble(words[4].trim());
                    int cores = Integer.parseInt(words[5].trim());
                    String socket = words[6].trim();
                    boolean hasIGPU = Boolean.parseBoolean(words[7].trim());
                    this.cpuList.add(new CPU(id, name, price, requiredRP, clockGHz, cores, socket, hasIGPU));
                }
            }
            inp.close();
        }
        catch(FileNotFoundException e)
        {
            System.out.println(e);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    
    private void loadMotherBoards(String filePath)
    {
        this.moboList.clear();
        try
        {
            File file = new File(filePath);
            Scanner inp = new Scanner(file);
            while(inp.hasNextLine())
            {
                String line = inp.nextLine().trim();
                if(line.isEmpty())
                {
                    continue;
                }
                String[] words = line.split("\\|");
                if(words.length >= 8)
                {
                    String id = words[0].trim();
                    String name = words[1].trim();
                    double price = Double.parseDouble(words[2].trim());
                    int requiredRP = Integer.parseInt(words[3].trim());
                    String socket = words[4].trim();
                    String ramType = words[5].trim();
                    int maxRamGB = Integer.parseInt(words[6].trim());
                    int maxNvmeGen = Integer.parseInt(words[7].trim());
                    this.moboList.add(new MotherBoard(id, name, price, requiredRP, socket, ramType, maxRamGB, maxNvmeGen));
                }
            }
            inp.close();
        }
        catch(FileNotFoundException e)
        {
            System.out.println(e);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    private void loadRAMs(String filePath)
    {
        this.ramList.clear();
        try
        {
            File file = new File(filePath);
            Scanner inp = new Scanner(file);
            while(inp.hasNextLine())
            {
                String line = inp.nextLine().trim();
                if(line.isEmpty())
                {
                    continue;
                }
                String[] words = line.split("\\|");
                if(words.length >= 7)
                {
                    String id = words[0].trim();
                    String name = words[1].trim();
                    double price = Double.parseDouble(words[2].trim());
                    int requiredRP = Integer.parseInt(words[3].trim());
                    String ramType = words[4].trim();
                    int capacityGB = Integer.parseInt(words[5].trim());
                    int speedMHz = Integer.parseInt(words[6].trim());
                    this.ramList.add(new RAM(id, name, price, requiredRP, ramType, capacityGB, speedMHz));
                }
            }
            inp.close();
        }
        catch(FileNotFoundException e)
        {
            System.out.println(e);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    private void loadStorage(String filePath)
    {
        this.storageList.clear();
        try
        {
            File file = new File(filePath);
            Scanner inp = new Scanner(file);
            while(inp.hasNextLine())
            {
                String line = inp.nextLine().trim();
                if(line.isEmpty())
                {
                    continue;
                }
                String[] words = line.split("\\|");
                if(words.length >= 8)
                {
                    String id = words[0].trim();
                    String name = words[1].trim();
                    double price = Double.parseDouble(words[2].trim());
                    int requiredRP = Integer.parseInt(words[3].trim());
                    String storageType = words[4].trim();
                    String interfaceType = words[5].trim();
                    int nvmeGen = Integer.parseInt(words[6].trim());
                    int capacityGB = Integer.parseInt(words[7].trim());
                    this.storageList.add(new Storage(id, name, price, requiredRP, storageType, interfaceType, nvmeGen, capacityGB));
                }
            }
            inp.close();
        }
        catch(FileNotFoundException e)
        {
            System.out.println(e);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    private void loadGPUs(String filePath)
    {
        this.gpuList.clear();
        try
        {
            File file = new File(filePath);
            Scanner inp = new Scanner(file);
            while(inp.hasNextLine())
            {
                String line = inp.nextLine().trim();
                if(line.isEmpty())
                {
                    continue;
                }
                String[] words = line.split("\\|");
                if(words.length >= 6)
                {
                    String id = words[0].trim();
                    String name = words[1].trim();
                    double price = Double.parseDouble(words[2].trim());
                    int requiredRP = Integer.parseInt(words[3].trim());
                    int vramGB = Integer.parseInt(words[4].trim());
                    int performanceScore = Integer.parseInt(words[5].trim());
                    this.gpuList.add(new GPU(id, name, price, requiredRP, vramGB, performanceScore));
                }
            }
            inp.close();
        }
        catch(FileNotFoundException e)
        {
            System.out.println(e);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    private void loadDisplays(String filePath)
    {
        this.displayList.clear();
        try
        {
            File file = new File(filePath);
            Scanner inp = new Scanner(file);
            while(inp.hasNextLine())
            {
                String line = inp.nextLine().trim();
                if(line.isEmpty())
                {
                    continue;
                }
                String[] words = line.split("\\|");
                if(words.length >= 8)
                {
                    String id = words[0].trim();
                    String name = words[1].trim();
                    double price = Double.parseDouble(words[2].trim());
                    int requiredRP = Integer.parseInt(words[3].trim());
                    double sizeInches = Double.parseDouble(words[4].trim());
                    String resolution = words[5].trim();
                    int refreshRateHz = Integer.parseInt(words[6].trim());
                    String panelType = words[7].trim();
                    this.displayList.add(new Display(id, name, price, requiredRP, sizeInches, resolution, refreshRateHz, panelType));
                }
            }
            inp.close();
        }
        catch(FileNotFoundException e)
        {
            System.out.println(e);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
    
    public boolean saveCompanyProfile(CompanyProfile profile)
    {
        if(profile == null)
        {
            return false;
        }
        File dir = new File(saveFolderPath);
        if(!dir.exists())
        {
            dir.mkdirs();
        }
        String fileName = saveFolderPath + profile.getCompanyName() + ".txt";
        try
        {
            Formatter formatter = new Formatter(fileName);
            formatter.format("%s%n", profile.toSaveString());
            for(LaptopModel model : profile.getActiveModels())
            {
                formatter.format("MODEL|%s%n", model.toSaveString());
            }
            for(LaptopModel model : profile.getDiscontinuedModels())
            {
                formatter.format("MODEL|%s%n", model.toSaveString());
            }
            formatter.close();
            return true;
        }
        catch(FileNotFoundException e)
        {
            System.out.println(e);
            return false;
        }
        catch(Exception e)
        {
            System.out.println(e);
            return false;
        }
    }
    public CompanyProfile loadCompanyProfile(String companyName)
    {
        String fileName = saveFolderPath + companyName + ".txt";
        File file = new File(fileName);
        if(!file.exists())
        {
            return null;
        }
        try
        {
            Scanner inp = new Scanner(file);
            if(!inp.hasNextLine())
            {
                inp.close();
                return null;
            }
            String profileLine = inp.nextLine().trim();
            String[] words = profileLine.split("\\|");
            if(words.length < 13)
            {
                inp.close();
                return null;
            }
            CompanyProfile profile = new CompanyProfile(
                words[0].trim(),
                Double.parseDouble(words[1].trim()),
                Integer.parseInt(words[2].trim()),
                Double.parseDouble(words[3].trim()),
                Integer.parseInt(words[4].trim()),
                Integer.parseInt(words[5].trim()),
                Integer.parseInt(words[6].trim()),
                Integer.parseInt(words[7].trim()),
                Double.parseDouble(words[8].trim()),
                Double.parseDouble(words[9].trim()),
                Integer.parseInt(words[10].trim()),
                Double.parseDouble(words[11].trim()),
                Double.parseDouble(words[12].trim())
            );
            while(inp.hasNextLine())
            {
                String line = inp.nextLine().trim();
                if(line.startsWith("MODEL|"))
                {
                    String modelData = line.substring(6);
                    LaptopModel model = parseLaptopModel(modelData);
                    if(model != null)
                    {
                        profile.addModel(model);
                    }
                }
            }
            inp.close();
            return profile;
        }
        catch(FileNotFoundException e)
        {
            System.out.println(e);
            return null;
        }
        catch(Exception e)
        {
            System.out.println(e);
            return null;
        }
    }
    
    private LaptopModel parseLaptopModel(String data)
    {
        String[] words = data.split("\\|");
        if(words.length < 16)
        {
            return null;
        }
        String modelName = words[0].trim();
        String segment = words[1].trim();
        CPU cpu = findCPUByID(words[2].trim());
        MotherBoard mobo = findMotherBoardByID(words[3].trim());
        RAM ram = findRAMByID(words[4].trim());
        Storage storage1 = findStorageByID(words[5].trim());
        Storage storage2 = findStorageByID(words[6].trim());
        GPU gpu = findGPUByID(words[7].trim());
        Display display = findDisplayByID(words[8].trim());
        double retailPrice = Double.parseDouble(words[9].trim());
        boolean hasBacklit = Boolean.parseBoolean(words[10].trim());
        double engRating = Double.parseDouble(words[11].trim());
        boolean hasBalanced = Boolean.parseBoolean(words[12].trim());
        int totalSold = Integer.parseInt(words[13].trim());
        boolean active = Boolean.parseBoolean(words[14].trim());
        int launchTimeLine = Integer.parseInt(words[15].trim());
        LaptopModel model = new LaptopModel(modelName, segment, cpu, mobo, ram, storage1, storage2, gpu, display, retailPrice, hasBacklit, launchTimeLine);
        model.setEngineeringRating(engRating);
        model.setHasBalancedSpecs(hasBalanced);
        model.recordUnitsSold(totalSold);
        model.setActiveOnMarket(active);
        return model;
    }
    
    public List<String> getSavedCompanyNames()
    {
        List<String> Companies = new ArrayList<>();
        File dir = new File(saveFolderPath);
        if(dir.exists() && dir.isDirectory())
        {
            File[] files = dir.listFiles();
            if(files != null)
            {
                for(int i = 0; i < files.length; i++)
                {
                    File listFiles = files[i];
                    if(listFiles.isFile() && listFiles.getName().endsWith(".txt"))
                    {
                        String name = listFiles.getName();
                        Companies.add(name.substring(0, name.length() - 4));
                    }
                }
            }
        }
        return Companies;
    }
    
    public CPU findCPUByID(String id)
    {
        if(id == null || id.equalsIgnoreCase("NULL"))
        {
            return null;
        }
        for(int i = 0; i < this.cpuList.size(); i++)
        {
            CPU currentCPU = this.cpuList.get(i);
            if(currentCPU.getComponentID().equalsIgnoreCase(id))
            {
                return currentCPU;
            }
        }
        return null;
    }
    public MotherBoard findMotherBoardByID(String id)
    {
        if(id == null || id.equalsIgnoreCase("NULL"))
        {
            return null;
        }
        for(int i = 0; i < this.moboList.size(); i++)
        {
            MotherBoard currentMotherBoard = this.moboList.get(i);
            if(currentMotherBoard.getComponentID().equalsIgnoreCase(id))
            {
                return currentMotherBoard;
            }
        }
        return null;
    }
    public RAM findRAMByID(String id)
    {
        if(id == null || id.equalsIgnoreCase("NULL"))
        {
            return null;
        }
        for(int i = 0; i < this.ramList.size(); i++)
        {
            RAM currentRAM = this.ramList.get(i);
            if(currentRAM.getComponentID().equalsIgnoreCase(id))
            {
                return currentRAM;
            }
        }
        return null;
    }
    public Storage findStorageByID(String id)
    {
        if(id == null || id.equalsIgnoreCase("NULL"))
        {
            return null;
        }
        for(int i = 0; i < this.storageList.size(); i++)
        {
            Storage currentStorage = this.storageList.get(i);
            if(currentStorage.getComponentID().equalsIgnoreCase(id))
            {
                return currentStorage;
            }
        }
        return null;
    }

    public GPU findGPUByID(String id)
    {
        if(id == null || id.equalsIgnoreCase("NULL"))
        {
            return null;
        }
        for(int i = 0; i < this.gpuList.size(); i++)
        {
            GPU currentGPU = this.gpuList.get(i);
            if(currentGPU.getComponentID().equalsIgnoreCase(id))
            {
                return currentGPU;
            }
        }
        return null;
    }
    public Display findDisplayByID(String id)
    {
        if(id == null || id.equalsIgnoreCase("NULL"))
        {
            return null;
        }
        for(int i = 0; i < this.displayList.size(); i++)
        {
            Display currentDisplay = this.displayList.get(i);
            if(currentDisplay.getComponentID().equalsIgnoreCase(id))
            {
                return currentDisplay;
            }
        }
        return null;
    }
    public List<CPU> getCpuList()
    {
        return this.cpuList;
    }
    public List<MotherBoard> getMoboList()
    {
        return this.moboList;
    }
    public List<RAM> getRamList()
    {
        return this.ramList;
    }
    public List<Storage> getStorageList()
    {
        return this.storageList;
    }
    public List<GPU> getGpuList()
    {
        return this.gpuList;
    }
    public List<Display> getDisplayList()
    {
        return this.displayList;
    }
}
