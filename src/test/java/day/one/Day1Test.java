package day.one;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;

public class Day1Test {

    @Test
    void sampleDataPart1() {
        Day1 day1 = new Day1(Data.SAMPLE_INPUT);
        assertThat(day1.solve(Map.Entry.comparingByValue(Comparator.reverseOrder()))).isEqualTo(186276);
    }


    @Test
    void part1() {
        Day1 day1 = new Day1(Data.INPUT);
        assertThat(day1.solve(Map.Entry.comparingByValue(Comparator.reverseOrder()))).isEqualTo(145344468);
    }

    @Test
    void sampleDataPart2() {
        Day1 day1 = new Day1(Data.SAMPLE_INPUT);
        assertThat(day1.solve(Map.Entry.comparingByValue())).isEqualTo(193050);
    }

    @Test
    void part2() {
        Day1 day1 = new Day1(Data.INPUT);
        assertThat(day1.solve(Map.Entry.comparingByValue())).isEqualTo(11290448);
    }
}
