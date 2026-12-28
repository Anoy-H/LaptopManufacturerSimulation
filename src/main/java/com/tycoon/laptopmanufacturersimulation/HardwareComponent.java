package com.tycoon.laptopmanufacturersimulation;

public abstract class HardwareComponent {
    protected String componentID;
    protected String componentName;
    protected double manufacPrice;
    protected int rpRequired;
    
    public HardwareComponent(String componentID, 
            String componentName, 
            double manufacPrice, 
            int rpRequired)
    {
        this.componentID = componentID;
        this.componentName = componentName;
        this.manufacPrice = manufacPrice;
        this.rpRequired = rpRequired;
    }
    
    public abstract String getFormattedSpecs();
    
    public String getComponentID()
    {
        return this.componentID;
    }
    public String getComponentName()
    {
        return this.componentName;
    }
    public double getManufacPrice()
    {
        return this.manufacPrice;
    }
    public int getRpRequired()
    {
        return this.rpRequired;
    }
}
