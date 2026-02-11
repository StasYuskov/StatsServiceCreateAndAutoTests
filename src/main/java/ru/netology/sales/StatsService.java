package ru.netology.sales;

public class StatsService {

    public int sumSales (int[] sales) {
        int sumSale = 0;
        for (int sale : sales) {
            sumSale += sale;
        }
        return sumSale;
    }

    public double avgSumSale (int[] sales) {
        int sumSale = sumSales(sales);
        double avgSumSale = (double) sumSale / 12;
        return avgSumSale;
    }

    public int maxSaleMonth (int[] sales) {
        int monthIndex = 0;
        int maxMonth = 0;
        for (int sale : sales) {
            if (sale >= sales[maxMonth]) {
                maxMonth = monthIndex;
            }
            monthIndex += 1;
        }
        return maxMonth + 1;
    }

    public int minSaleMonth (int[] sales) {
        int monthIndex = 0;
        int minMonth = 0;
        for (int sale : sales) {
            if (sale <= sales[minMonth]) {
                minMonth = monthIndex;
            }
            monthIndex += 1;
        }
        return minMonth + 1;
    }

    public int countMonthLessAvg (int[] sales) {
        double avgSale = avgSumSale(sales);
        int countMonthLessMinAvg = 0;
        for (int sale : sales) {
            if (sale < avgSale) {
                countMonthLessMinAvg++;
            }
        }
        return countMonthLessMinAvg;
    }

    public int countMonthMoreAvg (int[] sales) {
        double avgSale = avgSumSale(sales);
        int countMonthMoreMinAvg = 0;
        for (int sale : sales) {
            if (sale < avgSale) {
                countMonthMoreMinAvg++;
            }
        }
        return countMonthMoreMinAvg;
    }
}
