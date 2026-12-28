package com.tycoon.laptopmanufacturersimulation;

public class GPU extends HardwareComponent
{
    private int vramCapacityGB;
    private int graphicsBenchmarkScore;
    public GPU(String componentID,
            String componentName,
            double manufacPrice,
            int rpRequired,
            int vramCapacityGB,
            int graphicsBenchmarkScore)
    {   
        super(componentID, componentName, manufacPrice, rpRequired);
        this.vramCapacityGB = vramCapacityGB;
        this.graphicsBenchmarkScore = graphicsBenchmarkScore;
    
    }
    
    public int getVramCapacityGB()
    {
       return this.vramCapacityGB;
    }
    
    
    public int getGraphicsBenchmark()
    {
     
        return this.graphicsBenchmarkScore;
    
    }
   @Override
    public  String getFormattedSpecs()
    {
       return this.componentID + "|" + this.componentName + "|" + this.manufacPrice + "|" + this.rpRequired + "|" + this.vramCapacityGB + "|" + this.graphicsBenchmarkScore;
    } 
}
