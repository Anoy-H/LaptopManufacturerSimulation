package com.tycoon.laptopmanufacturersimulation;

public class Display extends HardwareComponent
{
    private double screenSizeInches;
    private String screenResolution;
    private int refreshRateHz;
    private String panelType;

    public Display(String componentID,
        String componentName,
        double manufacPrice,
        int rpRequired,
        double screenSizeInches,
        String screenResolution,
        int refreshRateHz,
        String panelType)
    {
        super(componentID, componentName, manufacPrice, rpRequired);

        this.screenSizeInches = screenSizeInches;
        this.screenResolution = screenResolution;
        this.refreshRateHz = refreshRateHz;
        this.panelType = panelType;
    }

    public double getScreenSizeInches()
    {
        return this.screenSizeInches;
    }

    public String getScreenResolution()
    {
        return this.screenResolution;
    }

    public int getRefreshRateHz()
    {
        return this.refreshRateHz;
    }

    public String getPanelType()
    {
        return this.panelType;
    }

    @Override
    public String getFormattedSpecs()
    {
        return this.componentID + "|" + this.componentName + "|" + this.manufacPrice + "|" + this.rpRequired + "|" + this.screenSizeInches + "|" + this.screenResolution + "|" + this.refreshRateHz + "|" + this.panelType;
    }
}
