package com.tycoon.laptopmanufacturersimulation;

import java.util.ArrayList;
import java.util.List;
public class MarketEngine {
    public boolean checkBalancedSpecs(LaptopModel model)
    {
        if(!model.isHardwareValid())
        {
            return false;
        }
        String segment = model.getTargetSegment();
        CPU cpu = model.getCpu();
        RAM ram = model.getRam();
        GPU gpu = model.getGpu();
        int totalStorageGB = model.getTotalStorageCapacityGB();
        int launchTime = model.getLaunchTimeLine();

        int minRamGB = 2;
        int minStorageGB = 120;
        int minCpuCores = 2;
        if(launchTime >= 168)
        {
            minRamGB = 8;
            minStorageGB = 500;
            minCpuCores = 4;
        }
        else if(launchTime >= 108)
        {
            minRamGB = 4;
            minStorageGB = 500;
            minCpuCores = 4;
        }
        else if(launchTime >= 48)
        {
            minRamGB = 4;
            minStorageGB = 250;
            minCpuCores = 2;
        }
        if(segment.equalsIgnoreCase("Gaming") || segment.equalsIgnoreCase("Creator"))
        {
            if(gpu == null || ram.getRamCapacityGB() < minRamGB * 2 || cpu.getCoreCount() < minCpuCores || totalStorageGB < minStorageGB * 2)
            {
                return false;
            }
        }
        else if(segment.equalsIgnoreCase("Workstation"))
        {
            if(ram.getRamCapacityGB() < minRamGB * 2 || cpu.getCoreCount() < minCpuCores || totalStorageGB < minStorageGB * 2)
            {
                return false;
            }
        }
        else
        {
            if(ram.getRamCapacityGB() < minRamGB || cpu.getCoreCount() < minCpuCores || totalStorageGB < minStorageGB)
            {
                return false;
            }
        }
        if(gpu != null)
        {
            int gpuScore = gpu.getGraphicsBenchmark();
            int cpuCores = cpu.getCoreCount();
            int ramGB = ram.getRamCapacityGB();

            if(gpuScore >= 12000 && (cpuCores < 6 || ramGB < 16))
            {
                return false;
            }
            else if(gpuScore >= 5000 && (cpuCores < 4 || ramGB < 8))
            {
                return false;
            }
            else if(gpuScore >= 1500 && (cpuCores < 2 || ramGB < 4))
            {
                return false;
            }
        }
        return true;
    }

    public double calculateEngineeringRating(LaptopModel model)
    {
        if(!model.isHardwareValid())
        {
            return 0;
        }

        CPU cpu = model.getCpu();
        RAM ram = model.getRam();
        GPU gpu = model.getGpu();
        Display display = model.getDisplayPanel();
        int totalStorageGB = model.getTotalStorageCapacityGB();
        double rating = 2 + (cpu.getCoreCount() * 0.25) + (cpu.getBaseClockSpeed() * 0.35);

        if(ram.getRamCapacityGB() >= 32)
        {
            rating += 1.5;
        }
        else if(ram.getRamCapacityGB() >= 16)
        {
            rating += 1.2;
        }
        else if(ram.getRamCapacityGB() >= 8)
        {
            rating += 0.9;
        }
        else if(ram.getRamCapacityGB() >= 4)
        {
            rating += 0.6;
        }
        else
        {
            rating += 0.3;
        }

        if(totalStorageGB >= 1000)
        {
            rating += 1.0;
        }
        else if(totalStorageGB >= 500)
        {
            rating += 0.7;
        }
        else
        {
            rating += 0.4;
        }

        if(gpu != null)
        {
            double gpuBonus = gpu.getGraphicsBenchmark() / 6000.0;
            if(gpuBonus > 2.0)
            {
                gpuBonus = 2.0;
            }
            rating += gpuBonus;
        }

        if(display.getRefreshRateHz() >= 120)
        {
            rating += 0.6;
        }
        if(display.getPanelType().equalsIgnoreCase("OLED") || display.getPanelType().equalsIgnoreCase("Mini-LED"))
        {
            rating += 0.7;
        }
        else if(display.getPanelType().equalsIgnoreCase("IPS"))
        {
            rating += 0.4;
        }

        if(model.isHasBacklitKeyboard())
        {
            rating += 0.2;
        }

        boolean balanced = checkBalancedSpecs(model);
        model.setHasBalancedSpecs(balanced);
        if(balanced)
        {
            rating += 0.8;
        }
        else
        {
            rating -= 0.7;
        }

        if(rating > 10.0)
        {
            rating = 10.0;
        }
        if(rating < 1.0)
        {
            rating = 1.0;
        }

        rating = (int)(rating * 10) / 10.0;
        model.setEngineeringRating(rating);
        return rating;
    }

    public String simulateMonth(CompanyProfile profile)
    {
        int currentTimeLine = profile.getTimeLine();
        int currentMonth = profile.getCurrentMonth();
        List<LaptopModel> activeModels = profile.getActiveModels();
        List<LaptopModel> modelsToDiscontinue = new ArrayList<>();
        int totalMonthUnits = 0;
        double totalMonthRevenue = 0;
        double totalMonthModelProfit = 0;
        int totalMonthRP = 0;
        double operatingCost = profile.getOperatingCost();

        String report = "Monthly Sales Report " + profile.getFormattedDateWithTimeLine() + "\n";
        if(activeModels.isEmpty())
        {
            report += "No active models on this month.\n";
        }
        else
        {
            for(int i = 0; i < activeModels.size(); i++)
            {
                LaptopModel model = activeModels.get(i);
                int ageMonths = currentTimeLine - model.getLaunchTimeLine();
                if(ageMonths < 0)
                {
                    ageMonths = 0;
                }

                double lifecycleFactor = getLifecycleFactor(ageMonths);

                if(lifecycleFactor <= 0)
                {
                    report += model.getLaptopModelName() + " [" + model.getTargetSegment() + "]: 0 units sold (Lifecycle ended -> Discontinued)\n";
                    modelsToDiscontinue.add(model);
                    continue;
                }

                double rating = model.getEngineeringRating();
                if(rating <= 0)
                {
                    rating = calculateEngineeringRating(model);
                }

                double cost = model.calculateManufacCost();
                double price = model.getRetailSellingPrice();
                double priceRatio = cost > 0 ? price / cost : 1.0;

                double priceDemand = 0.0;
                if(priceRatio <= 1.2)
                {
                    priceDemand = 1.2;
                }
                else if(priceRatio <= 1.5)
                {
                    priceDemand = 0.9;
                }
                else if(priceRatio <= 1.9)
                {
                    priceDemand = 0.6;
                }
                else if(priceRatio <= 2.5)
                {
                    priceDemand = 0.2;
                }
                else if(priceRatio <= 3.5)
                {
                    priceDemand = 0.05;
                }

                double marketFactor = 0.75 + (Math.random() * 0.40);
                double roll = Math.random();
                String statusNote = "";
                if(rating < 5.0 && roll < 0.25)
                {
                    marketFactor = 0.3;
                    statusNote = " (Poor market response)";
                }
                else if(roll < 0.10)
                {
                    marketFactor = 0.4;
                    statusNote = " (Slow sales month)";
                }

                double reputationFactor = 0.6 + (profile.getBrandReputation() / 100.0);
                int unitsSold = (int)((rating * 15.0) * reputationFactor * priceDemand * lifecycleFactor * marketFactor);
                if(unitsSold < 0)
                {
                    unitsSold = 0;
                }

                double modelRevenue = unitsSold * price;
                double modelProfit = unitsSold * model.calculateProfitPerUnit();

                model.recordUnitsSold(unitsSold);
                totalMonthUnits += unitsSold;
                totalMonthRevenue += modelRevenue;
                totalMonthModelProfit += modelProfit;

                int modelRP = 0;
                if(modelProfit > 0)
                {
                    modelRP = (unitsSold / 60) + (int)(rating / 2.0);
                    if(modelRP < 1 && unitsSold >= 20)
                    {
                        modelRP = 1;
                    }
                    totalMonthRP += modelRP;
                }

                if(modelProfit < 0)
                {
                    profile.updateReputation(-0.5);
                }
                else if(rating >= 7.5 && unitsSold > 0)
                {
                    profile.updateReputation(0.8);
                }
                else if(rating >= 5.5 && unitsSold > 0)
                {
                    profile.updateReputation(0.3);
                }
                else if(rating < 4.0)
                {
                    profile.updateReputation(-0.5);
                }
                report += model.getLaptopModelName() + " [" + model.getTargetSegment() + "]: " + unitsSold + " units sold" + statusNote + " | Revenue: " + (long)modelRevenue + " BDT | Profit: " + (long)modelProfit + " BDT\n";
            }
        }
        for(int i = 0; i < modelsToDiscontinue.size(); i++)
        {
            profile.discontinueModel(modelsToDiscontinue.get(i).getLaptopModelName());
        }

        double netProfit = totalMonthModelProfit - operatingCost;
        if(netProfit > 0)
        {
            profile.addCash(netProfit);
        }
        else if(netProfit < 0)
        {
            profile.forceDeductCash(-netProfit);
        }
        profile.addResearchPoints(totalMonthRP);
        profile.recordMonthly(totalMonthUnits, totalMonthRevenue, netProfit);

        report += "\nMonth Totals: " + totalMonthUnits + " units sold | Revenue: " + (long)totalMonthRevenue + " BDT | Model Profit: " + (long)totalMonthModelProfit + " BDT\n";
        report += "Monthly Operating Cost: " + (long)operatingCost + " BDT | Net Profit: " + (long)netProfit + " BDT\n";
        report += "Research Points Earned: +" + totalMonthRP + " RP (Total: " + profile.getResearchPoints() + " RP)\n";
        report += "Updated Balance: " + (long)profile.getBalance() + " BDT | Reputation: " + profile.getBrandReputation() + "\n";
        if(profile.getBalance() < 0)
        {
            report += "\nCompany is running on loans.\n";
        }
        if(currentMonth == 12)
        {
            report += "\n" + profile.getYearlySalesReport();
            profile.resetYearlyReport();
        }
        profile.setLastMonthlyReport(report);
        profile.advanceMonth();
        return report;
    }

    private double getLifecycleFactor(int ageMonths)
    {
        if(ageMonths < 6)
        {
            return 1.0;
        }
        else if(ageMonths < 12)
        {
            return 0.85;
        }
        else if(ageMonths < 18)
        {
            return 0.65;
        }
        else if(ageMonths < 24)
        {
            return 0.45;
        }
        else if(ageMonths < 30)
        {
            return 0.25;
        }
        else if(ageMonths < 36)
        {
            return 0.1;
        }
        return 0;
    }
}
