package com.tycoon.laptopmanufacturersimulation;


public class LaptopModel {
    private String laptopModelName;
    private String targetSegment;
    private CPU cpu;
    private MotherBoard mobo;
    private RAM ram;
    private Storage storage1;
    private Storage storage2;
    private GPU gpu;
    private Display displayPanel;
    private double retailSellingPrice;
    private boolean hasBacklitKeyboard;
    private double engineeringRating;
    private boolean hasBalancedSpecs;
    private int totalUnitSold;
    private boolean activeOnMarket;
    public static final double keyboardTrackpadPrice = 1500;
    public static final double keyboardBTrackpadPrice = 2000;
    private int launchTimeLine;

    public LaptopModel(String laptopModelName,
        String targetSegment, 
        CPU cpu,
        MotherBoard mobo,
        RAM ram,
        Storage storage1,
        Storage storage2,
        GPU gpu,
        Display displayPanel,
        double retailSellingPrice,
        boolean hasBacklitKeyboard,
        int launchTimeLine)
    {
        this.laptopModelName = laptopModelName;
        this.targetSegment = targetSegment;
        this.cpu = cpu;
        this.mobo = mobo;
        this.ram = ram;
        this.storage1 = storage1;
        this.storage2 = storage2;
        this.gpu = gpu;
        this.displayPanel = displayPanel;
        this.retailSellingPrice = retailSellingPrice;
        this.hasBacklitKeyboard = hasBacklitKeyboard;
        this.engineeringRating = 0;
        this.hasBalancedSpecs = false;
        this.totalUnitSold = 0;
        this.activeOnMarket = true;
        this.launchTimeLine = launchTimeLine;
    }
    
    public boolean isHardwareValid() {
        if(cpu == null || mobo == null || ram == null || storage1 == null || displayPanel == null)
        {
            return false;
        }
        if(!(mobo.isCompatibleWithProcessor(cpu))) {
            return false;
        }
        if(!(ram.isCompatibleWithMotherBoard(mobo))) {
            return false;
        }
        if(!(storage1.isCompatibleWithMotherBoard(mobo))) {
            return false;
        }
        if(storage2 != null && !storage2.isCompatibleWithMotherBoard(mobo)) 
        {
            return false;
        }
        if(!cpu.getHasIntegratedGraphics() && gpu == null) 
        {
            return false;
        }
        return true;
    }
    
    public double calculateManufacCost()
    {
        double totalManufacCost = 0;
        if(this.cpu != null)
        {
            totalManufacCost += this.cpu.manufacPrice;
        }
        if(this.mobo != null)
        {
            totalManufacCost += this.mobo.manufacPrice;
        }
        if(this.ram != null)
        {
            totalManufacCost+= this.ram.manufacPrice;
        }
        if(this.storage1 != null)
        {
            totalManufacCost += this.storage1.manufacPrice;
        }
        if(this.storage2 != null)
        {
            totalManufacCost += this.storage2.manufacPrice;
        }
        if(this.gpu != null)
        {
            totalManufacCost += this.gpu.manufacPrice;
        }
        if(this.displayPanel != null)
        {
            totalManufacCost += this.displayPanel.manufacPrice;
        }
        if(hasBacklitKeyboard)
        {
            totalManufacCost += keyboardBTrackpadPrice;
        }
        else
        {
            totalManufacCost += keyboardTrackpadPrice;
        }
        return totalManufacCost;
    }
    
    public double calculateProfitPerUnit()
    {
        return retailSellingPrice - calculateManufacCost();
    }
    public int getTotalStorageCapacityGB()
    {
        int totalGB = 0;
        if(this.storage1 != null)
        {
            totalGB += this.storage1.getCapacityGB();
        }
        if(this.storage2 != null)
        {
            totalGB += this.storage2.getCapacityGB();
        }
        return totalGB;
    }
    
    public boolean hasDedicatedGPU()
    {
        return this.gpu != null;
    }
    public boolean hasSecondaryStorage()
    {
        return this.storage2 != null;
    }
    
    public void recordUnitsSold(int unitsSoldThisTimeLine)
    {
        if(unitsSoldThisTimeLine > 0)
        {
            this.totalUnitSold += unitsSoldThisTimeLine;
        }
    }
    public void discontinueModel()
    {
        this.activeOnMarket = false;
    }
    
    public String toSaveString()
    {
        String cpuId = "NULL";
        String moboId = "NULL";
        String ramId = "NULL";
        String storage1Id = "NULL";
        String storage2Id = "NULL";
        String gpuId = "NULL";
        String displayId = "NULL";
        if (this.cpu != null)
        {
            cpuId = this.cpu.getComponentID();
        }
        if(this.mobo != null)
        {
            moboId = this.mobo.getComponentID();
        }
        if(this.ram != null)
        {
            ramId = this.ram.getComponentID();
        }
        if(this.storage1 != null)
        {
            storage1Id = this.storage1.getComponentID();
        }      
        if(this.storage2 != null)
        {
            storage2Id = this.storage2.getComponentID();
        }
        if(this.gpu != null)
        {
            gpuId = this.gpu.getComponentID();
        }
        
        if(this.displayPanel != null)
        {
            displayId = this.displayPanel.getComponentID();
        }

        return this.laptopModelName + "|" + this.targetSegment + "|" + cpuId + "|" + moboId + "|" + ramId + "|" + storage1Id + "|" + storage2Id + "|" + gpuId + "|" + displayId + "|"
            + this.retailSellingPrice + "|" + this.hasBacklitKeyboard + "|" + this.engineeringRating + "|" + this.hasBalancedSpecs + "|" + this.totalUnitSold + "|" + this.activeOnMarket + "|" + this.launchTimeLine;
    }
    
    public String getLaptopModelName()
    {
        return this.laptopModelName;
    }
    public String getTargetSegment()
    {
        return this.targetSegment;
    }
    public CPU getCpu()
    {
        return this.cpu;
    }
    public MotherBoard getMobo()
    {
        return this.mobo;
    }
    public RAM getRam()
    {
        return this.ram;
    }
    public Storage getStorage1()
    {
        return this.storage1;
    }
    public Storage getStorage2()
    {
        return this.storage2;
    }
    public GPU getGpu()
    {
        return this.gpu;
    }
    public Display getDisplayPanel()
    {
        return this.displayPanel;
    }
    public double getRetailSellingPrice()
    {
        return this.retailSellingPrice;
    }
    public boolean isHasBacklitKeyboard()
    {
        return this.hasBacklitKeyboard;
    }
    public double getEngineeringRating()
    {
        return this.engineeringRating;
    }
    public boolean hasBalancedSpecs()
    {
        return this.hasBalancedSpecs;
    }
    public int getTotalUnitSold()
    {
        return this.totalUnitSold;
    }
    public boolean isActiveOnMarket()
    {
        return this.activeOnMarket;
    }
    public int getLaunchTimeLine()
    {
        return this.launchTimeLine;
    }
    
    public void setRetailSellingPrice(double retailSellingPrice)
    {
        if(retailSellingPrice >= 0)
        {
            this.retailSellingPrice = retailSellingPrice;
        }
    }
    public void setEngineeringRating(double engineeringRating)
    {
        this.engineeringRating = engineeringRating;
    }
    public void setHasBalancedSpecs(boolean hasBalancedSpecs)
    {
        this.hasBalancedSpecs = hasBalancedSpecs;
    }
    public void setActiveOnMarket(boolean activeOnMarket)
    {
        this.activeOnMarket = activeOnMarket;
    }
    public void setLaunchTimeLine(int launchTimeLine)
    {
        this.launchTimeLine = launchTimeLine;
    }
    
    public String getFormattedSummary()
    {
        String cpuName = "NULL";
        String moboName = "NULL";
        String ramName = "NULL";
        String storage1Name = "NULL";
        String storage2Name = "NULL";
        String gpuName = "Integrated Graphics";
        String displayName = "NULL";
        String backlitText = "No";
        if (this.hasBacklitKeyboard)
        {
            backlitText = "Yes";
        }
        String statusText = "Discontinued";
        if(this.activeOnMarket)
        {
            statusText = "Active";
        }
        if (this.cpu != null)
        {
            cpuName = this.cpu.getComponentName();
        }
        if(this.mobo != null)
        {
            moboName = this.mobo.getComponentName();
        }
        if (this.ram != null)
        {
            ramName = this.ram.getComponentName();
        }
        if(this.storage1 != null)
        {
            storage1Name = this.storage1.getComponentName();
        }
        if(this.storage2 != null)
        {
            storage2Name = this.storage2.getComponentName();
        }
        if(this.gpu != null)
        {
            gpuName = this.gpu.getComponentName();
        }
        if(this.displayPanel != null)
        {
            displayName = this.displayPanel.getComponentName();
        }
        return this.laptopModelName + " [" + this.targetSegment + "] (" + statusText + ")\n"
            + "  CPU: " + cpuName + " | MB: " + moboName + " | RAM: " + ramName + "\n" + "  Storage 1: " + storage1Name + " | Storage 2: " + storage2Name + "\n" + "  GPU: " + gpuName + " | Display: " + displayName + " | Backlit Keyboard: " + backlitText + "\n"
            + "  Cost: " + calculateManufacCost() + " BDT | Price: " + this.retailSellingPrice + " BDT | Profit/Unit: " + calculateProfitPerUnit() + " BDT\n" + "  Rating: " + this.engineeringRating + " | Balanced: " + this.hasBalancedSpecs + " | Total Sold: " + this.totalUnitSold + " | Launched: " + getLaunchDate();
    }
    private String getLaunchDate()
    {
        String[] Months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        int totalMonths = this.launchTimeLine - 1;
        if(totalMonths < 0)
        {
            totalMonths = 0;
        }
        int year = 2007 + (totalMonths / 12);
        int i = totalMonths % 12;
        return "1 " + Months[i] + " " + year;
    }

}