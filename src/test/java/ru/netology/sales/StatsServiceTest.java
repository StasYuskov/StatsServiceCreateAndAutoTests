package ru.netology.sales;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StatsServiceTest {

    @ParameterizedTest
    @MethodSource("provideSumSalesData")
    void sumSales(int[] sales, int expected) {
        StatsService service = new StatsService();
        int actual = service.sumSales(sales);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @MethodSource("provideAvgSalesData")
    void avgSumSale(int[] sales, double expected) {
        StatsService service = new StatsService();
        double actual = service.avgSumSale(sales);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @MethodSource("provideMaxMonthSalesData")
    void maxSaleMonth(int[] sales, int expected) {
        StatsService service = new StatsService();
        int actual = service.maxSaleMonth(sales);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @MethodSource("provideMinMonthSalesData")
    void minSaleMonth(int[] sales, int expected) {
        StatsService service = new StatsService();
        int actual = service.minSaleMonth(sales);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @MethodSource("provideCountMonthLessAvgSalesData")
    void countMonthLessAvg(int[] sales, int expected) {
        StatsService service = new StatsService();
        int actual = service.countMonthLessAvg(sales);
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @MethodSource("provideCountMonthMoreAvgSalesData")
    void countMonthMoreAvg(int[] sales, int expected) {
        StatsService service = new StatsService();
        int actual = service.countMonthMoreAvg(sales);
        assertEquals(expected, actual);
    }

    static Stream<Arguments> provideSumSalesData() {
        return Stream.of(
                Arguments.of(
                        new int[]{8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18},
                        180
                )
        );
    }

    static Stream<Arguments> provideAvgSalesData() {
        return Stream.of(
                Arguments.of(
                        new int[]{8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18},
                        15
                )
        );
    }

    static Stream<Arguments> provideMaxMonthSalesData() {
        return Stream.of(
                Arguments.of(
                        new int[]{8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18},
                        8
                )
        );
    }

    static Stream<Arguments> provideMinMonthSalesData() {
        return Stream.of(
                Arguments.of(
                        new int[]{8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18},
                        9
                )
        );
    }

    static Stream<Arguments> provideCountMonthLessAvgSalesData() {
        return Stream.of(
                Arguments.of(
                        new int[]{8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18},
                        5
                )
        );
    }

    static Stream<Arguments> provideCountMonthMoreAvgSalesData() {
        return Stream.of(
                Arguments.of(
                        new int[]{8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18},
                        5
                )
        );
    }

}