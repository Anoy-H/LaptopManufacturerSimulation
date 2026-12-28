package com.tycoon.laptopmanufacturersimulation;

public class CPU extends HardwareComponent{
    private double baseClockSpeed;
    private int coreCount;
    private String socketType;
    private boolean hasIntegratedGraphics;
    
    public CPU(String componentID, 
            String componentName, 
            double manufacPrice, 
            int rpRequired,
            double baseClockSpeed,
            int coreCount,
            String socketType,
            boolean hasIntegratedGraphics)
    {
        super(componentID, componentName, manufacPrice, rpRequired);
        this.baseClockSpeed = baseClockSpeed;
        this.coreCount = coreCount;
        this.socketType = socketType;
        this.hasIntegratedGraphics = hasIntegratedGraphics;
    }
    
    public double getBaseClockSpeed()
    {
        return this.baseClockSpeed;
    }
    public int getCoreCount()
    {
        return this.coreCount;
    }
    public String getSocketType()
    {
        return this.socketType;
    }
    public boolean getHasIntegratedGraphics()
    {
        return this.hasIntegratedGraphics;
    }
    
    @Override
    public String getFormattedSpecs()
    {
        return this.componentID + "|" + this.componentName + "|" + this.manufacPrice + "|" + this.rpRequired + "|" + this.baseClockSpeed + "|" + this.coreCount + "|"+ this.socketType + "|" + this.hasIntegratedGraphics;
    }
}
