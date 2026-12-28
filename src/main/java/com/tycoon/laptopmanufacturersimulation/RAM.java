package com.tycoon.laptopmanufacturersimulation;

public class RAM extends HardwareComponent{
    private String ramType;
    private int ramCapacityGB;
    private int ramSpeedMHz;
    public RAM(String componentID, 
            String componentName, 
            double manufacPrice,
            int rpRequired,
            String ramType,
            int ramCapacityGB,
            int ramSpeedMHz)
    {
        super(componentID, componentName, manufacPrice, rpRequired);
        this.ramType = ramType;
        this.ramCapacityGB = ramCapacityGB;
        this.ramSpeedMHz = ramSpeedMHz;
    }
    public boolean isCompatibleWithMotherBoard(MotherBoard other)
    {
        if(other == null || this.ramType == null)
        {
            return false;
        }
        boolean compatible = true;
        if(!(this.ramType.equals(other.getSupportedRAMType()) && (this.ramCapacityGB <= other.getMaxRAMCapacityGB())))
        {
            compatible = false;
        }
        return compatible;
    }
    public String getRamType()
    {
        return this.ramType;
    }
    public int getRamCapacityGB()
    {
        return this.ramCapacityGB;
    }
    public int getRamSpeedMHz()
    {
        return this.ramSpeedMHz;
    }
    @Override
    public  String getFormattedSpecs()
    {
       return this.componentID + "|" + this.componentName + "|" + this.manufacPrice + "|" + this.rpRequired + "|" + this.ramType + "|" + this.ramCapacityGB + "|" + this.ramSpeedMHz;
    }
}
