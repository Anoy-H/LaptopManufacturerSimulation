package com.tycoon.laptopmanufacturersimulation;


public class MotherBoard extends HardwareComponent
{
    
    private String socketType;
    private String supportedRAMType;
    private int maxRAMCapacityGB;
    private int supportedNVMEGenM;
    
    public MotherBoard(String componentID,
     String componentName,
     double manufacPrice,
     int rpRequired, 
     String socketType,
     String supportedRAMType, 
     int maxRAMCapacityGB,
     int supportedNVMEGenM)
    {
    
       super(componentID, componentName, manufacPrice, rpRequired);
       this.socketType = socketType;
       this.supportedRAMType = supportedRAMType;
       this.maxRAMCapacityGB = maxRAMCapacityGB;
       this.supportedNVMEGenM = supportedNVMEGenM;
    
    }
   public boolean isCompatibleWithProcessor(CPU other) 
    {
        if(other == null || this.socketType == null)
        {
            return false;
        }
        return this.socketType.equals(other.getSocketType());
    }
    public String getSupportedRAMType() 
    {
        return this.supportedRAMType;
    }
    public String getSocketType()
    {
        return this.socketType;
    }
    public int getMaxRAMCapacityGB()
    {
        return this.maxRAMCapacityGB;
    }
    public int getSupportedNVMEGenM()
    {
        return this.supportedNVMEGenM;
    }
    @Override
    public String getFormattedSpecs()
    {
       return this.componentID + "|" + this.componentName + "|" + this.manufacPrice + "|" + this.rpRequired + "|" + this.socketType + "|" + this.supportedRAMType + "|"+ this.maxRAMCapacityGB + "|" + this.supportedNVMEGenM;
    }
}
