package com.tycoon.laptopmanufacturersimulation;

public class Storage extends HardwareComponent{
    private String storageType;
    private String interfaceType;
    private int nvmeGen;
    private int capacityGB;
    
    public Storage(String componentID,
        String componentName,
        double manufacPrice,
        int rpRequired,
        String storageType,
        String interfaceType,
        int nvmeGen,
        int capacityGB)
    {
        super(componentID, componentName, manufacPrice, rpRequired);
        this.storageType = storageType;
        this.interfaceType = interfaceType;
        this.nvmeGen = nvmeGen;
        this.capacityGB = capacityGB;
    }
    public boolean isCompatibleWithMotherBoard(MotherBoard other)
    {
        if(other == null)
        {
            return false;
        }
        if(this.nvmeGen == 0)
        {
            return true;
        }
        return (other.getSupportedNVMEGenM() >= this.nvmeGen);
    }
    public String getStorageType()
    {
        return this.storageType;
    }
    public String getInterfaceType()
    {
        return this.interfaceType;
    }
    public int getNvmeGen()
    {
        return this.nvmeGen;
    }
    public int getCapacityGB()
    {
        return this.capacityGB;
    }
    @Override
    public String getFormattedSpecs()
    {
        return this.componentID + "|" + this.componentName + "|" + this.manufacPrice + "|" + this.rpRequired + "|" + this.storageType + "|" + this.interfaceType + "|" + this.nvmeGen + "|" + this.capacityGB;
    }
}
