package com.tycoon.laptopmanufacturersimulation;

import java.util.ArrayList;
import java.util.List;

public class CompanyProfile {
    private static double baseOperatingCost = 20000;
    private double operatingCost;

    private String companyName;
    private double Balance;
    private int researchPoints;
    private double brandReputation;
    private int currentYear;
    private int currentMonth;
    private int timeLine;
    private List<LaptopModel> activeModels;
    private List<LaptopModel> discontinuedModels;

    private int yearlyUnitsSold;
    private double yearlyRevenue;
    private double yearlyProfit;
    private int lifetimeUnitsSold;
    private double lifetimeRevenue;
    private double lifetimeProfit;

    private String lastMonthlyReport;

    private String[] Months = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};

    public CompanyProfile(String companyName, double startingCash)
    {
        this.companyName = companyName;
        this.Balance = startingCash;
        this.researchPoints = 0;
        this.operatingCost = baseOperatingCost;
        this.brandReputation = 50.0;
        this.currentYear = 2007;
        this.currentMonth = 1;
        this.timeLine = 1;
        this.activeModels = new ArrayList<>();
        this.discontinuedModels = new ArrayList<>();
        this.yearlyUnitsSold = 0;
        this.yearlyRevenue = 0;
        this.yearlyProfit = 0;
        this.lifetimeUnitsSold = 0;
        this.lifetimeRevenue = 0;
        this.lifetimeProfit = 0;
        this.lastMonthlyReport = "No monthly sales report yet.";
    }

    public CompanyProfile(String companyName,
            double Balance,
            int researchPoints,
            double brandReputation,
            int currentYear,
            int currentMonth,
            int timeLine,
            int yearlyUnitsSold,
            double yearlyRevenue,
            double yearlyProfit,
            int lifetimeUnitsSold,
            double lifetimeRevenue,
            double lifetimeProfit)
    {
        this.companyName = companyName;
        this.Balance = Balance;
        this.researchPoints = researchPoints;
        this.operatingCost = baseOperatingCost + (researchPoints * 500);
        this.brandReputation = brandReputation;
        this.currentMonth = currentMonth;
        this.currentYear = currentYear;
        this.timeLine = timeLine;
        this.activeModels = new ArrayList<>();
        this.discontinuedModels = new ArrayList<>();
        this.yearlyUnitsSold = yearlyUnitsSold;
        this.yearlyRevenue = yearlyRevenue;
        this.yearlyProfit = yearlyProfit;
        this.lifetimeUnitsSold = lifetimeUnitsSold;
        this.lifetimeRevenue = lifetimeRevenue;
        this.lifetimeProfit = lifetimeProfit;
        this.lastMonthlyReport = "No monthly sales report yet.";
    }

    public void updateOperatingCost()
    {
        this.operatingCost = baseOperatingCost + (this.researchPoints * 500);
    }

    public double getOperatingCost()
    {
        updateOperatingCost();
        return this.operatingCost;
    }

    public static double getBaseOperatingCost()
    {
        return baseOperatingCost;
    }

    public static void setBaseOperatingCost(double newBaseCost)
    {
        if(newBaseCost >= 0)
        {
            baseOperatingCost = newBaseCost;
        }
    }

    public void advanceMonth()
    {
        this.currentMonth += 1;
        if(this.currentMonth > 12)
        {
            this.currentMonth = 1;
            this.currentYear += 1;
        }
        this.timeLine += 1;
    }

    public String getFormattedDate()
    {
        return "1 " + this.Months[this.currentMonth - 1] + " " + this.currentYear;
    }

    public String getFormattedDateWithTimeLine()
    {
        return getFormattedDate() + " (TimeLine " + this.timeLine + ")";
    }

    public void addCash(double amount)
    {
        if(amount > 0)
        {
            this.Balance += amount;
        }
    }

    public boolean deductCash(double amount)
    {
        if(amount > 0 && this.Balance >= amount)
        {
            this.Balance -= amount;
            return true;
        }
        return false;
    }

    public void forceDeductCash(double amount)
    {
        if(amount > 0)
        {
            this.Balance -= amount;
        }
    }

    public void addResearchPoints(int rp)
    {
        if(rp > 0)
        {
            this.researchPoints += rp;
            updateOperatingCost();
        }
    }

    public void updateReputation(double repChange)
    {
        this.brandReputation += repChange;
        if(this.brandReputation < 0)
        {
            this.brandReputation = 0;
        }
        if(this.brandReputation > 100)
        {
            this.brandReputation = 100;
        }
    }

    public void addModel(LaptopModel model)
    {
        if(model != null)
        {
            if(model.isActiveOnMarket())
            {
                this.activeModels.add(model);
            }
            else
            {
                this.discontinuedModels.add(model);
            }
        }
    }

    public boolean discontinueModel(String modelName)
    {
        for(int i = 0; i < this.activeModels.size(); i++)
        {
            LaptopModel model = this.activeModels.get(i);
            if(model.getLaptopModelName().equalsIgnoreCase(modelName))
            {
                model.discontinueModel();
                this.activeModels.remove(i);
                this.discontinuedModels.add(model);
                return true;
            }
        }
        return false;
    }

    public void recordMonthly(int units, double revenue, double profit)
    {
        if(units > 0)
        {
            this.yearlyUnitsSold += units;
            this.lifetimeUnitsSold += units;
        }
        this.yearlyRevenue += revenue;
        this.yearlyProfit += profit;
        this.lifetimeRevenue += revenue;
        this.lifetimeProfit += profit;
    }

    public void resetYearlyReport()
    {
        this.yearlyUnitsSold = 0;
        this.yearlyRevenue = 0;
        this.yearlyProfit = 0;
    }

    public String getYearlySalesReport()
    {
        return "Yearly Sales Report " + this.currentYear + "\n"
                + "Total Units Sold: " + this.yearlyUnitsSold + "\n"
                + "Total Revenue: " + (long)this.yearlyRevenue + " BDT\n"
                + "Total Profit: " + (long)this.yearlyProfit + " BDT\n"
                + "Ending Cash Balance: " + (long)this.Balance + " BDT\n"
                + "Total Research Points: " + this.researchPoints + " RP\n"
                + "Monthly Operating Cost: " + (long)getOperatingCost() + " BDT\n";
    }

    public String getLifetimeSalesReport()
    {
        return "Lifetime Sales Report " + this.companyName + " (01 January 2007 to " + getFormattedDate() + ")\n"
                + "Active Models: " + this.activeModels.size() + "\n"
                + "Discontinued Models: " + this.discontinuedModels.size() + "\n"
                + "Total Units Sold: " + this.lifetimeUnitsSold + "\n"
                + "Total Revenue: " + (long)this.lifetimeRevenue + " BDT\n"
                + "Total Profit: " + (long)this.lifetimeProfit + " BDT\n"
                + "Current Cash Balance: " + (long)this.Balance + " BDT\n"
                + "Current Research Points: " + this.researchPoints + " RP\n"
                + "Monthly Operating Cost: " + (long)getOperatingCost() + " BDT\n";
    }

    public String toSaveString()
    {
        return this.companyName + "|"
                + this.Balance + "|" + this.researchPoints + "|" + this.brandReputation + "|" + this.currentYear + "|"
                + this.currentMonth + "|"
                + this.timeLine + "|"
                + this.yearlyUnitsSold + "|"
                + this.yearlyRevenue + "|"
                + this.yearlyProfit + "|" + this.lifetimeUnitsSold + "|"
                + this.lifetimeRevenue + "|" + this.lifetimeProfit;
    }

    public String getCompanyName()
    {
        return this.companyName;
    }

    public double getBalance()
    {
        return this.Balance;
    }

    public int getResearchPoints()
    {
        return this.researchPoints;
    }

    public double getBrandReputation()
    {
        return this.brandReputation;
    }

    public int getCurrentYear()
    {
        return this.currentYear;
    }

    public int getCurrentMonth()
    {
        return this.currentMonth;
    }

    public int getTimeLine()
    {
        return this.timeLine;
    }

    public List<LaptopModel> getActiveModels()
    {
        return this.activeModels;
    }

    public List<LaptopModel> getDiscontinuedModels()
    {
        return this.discontinuedModels;
    }

    public int getYearlyUnitsSold()
    {
        return this.yearlyUnitsSold;
    }

    public double getYearlyRevenue()
    {
        return this.yearlyRevenue;
    }

    public double getYearlyProfit()
    {
        return this.yearlyProfit;
    }

    public int getLifetimeUnitsSold()
    {
        return this.lifetimeUnitsSold;
    }

    public double getLifetimeRevenue()
    {
        return this.lifetimeRevenue;
    }

    public double getLifetimeProfit()
    {
        return this.lifetimeProfit;
    }

    public String getLastMonthlyReport()
    {
        return this.lastMonthlyReport;
    }

    public void setLastMonthlyReport(String lastMonthlyReport)
    {
        this.lastMonthlyReport = lastMonthlyReport;
    }
}