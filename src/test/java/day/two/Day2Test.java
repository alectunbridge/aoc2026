package day.two;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class Day2Test {


    public static final String INPUT = "bbvrgrbgogrbvrbgbrrbgogbvgbvrgvgbvrgovboggrovvvgvrgvrvogrrrbvgrbrggbbvbrgbgvvrrogvvobvgggrbogvvvbororobvgggbgbgrogvrgvvggbbvvbrggbgvgvggbovgbrrvrgrgggrgbrgbgbgobvbvvbbbbgbvgvrrrgrgrgrbggobbgbgvbvgrbgbrbvrovvvvbroobgvbbogovgroogbvgrvrgggvrroobgvbbgvorgvgogbobgobvvgoggrbrgbrgbgbbgogbvgrobbbvgvvgvrgbrbgbgvggrrbrovgggbrbvrgborrggvbbvbgbvrgvbvrbgggbrovgbobbvgrvbboggrrrbbrborovogvrrbororgvbrbobgovbbbvrbogvbogvgvbrorbbrbbggrogggbrgobbrggoogrogvrbvvrgvgvgggbvovobrvggvggbrbggrvboorbborbbggbrgggvgvgbogbbrogvbrggvrogrvvgvgbbvovgrgbgbgvvgvrvrbbrggbgvbbvbbbrbvborrbvvrgbrorbvvrvggboogbrvorbbovbgrrggbrvogvgvggbvbvgorggggrvrvvogbvorgvgbgggvggrgovbvgrvboovgovbbgorgovgbgoboggrvvvbgbvvvvvbbogvrbrvogrbrgvggrrrgbvgbbgrgbbggbrbgvrbgorbvbvgvgbbobrbbbobgvvvogvvvrbrgvvbgbbgogrgrgggvrrogbrbrrrbrrgbvrvbvrvovbvgbbbbgggggvbgbvgrgbbvbvgrgvrovvgvrggvvgvboborbrbobgbrbggbvrvgogbbgggvbvbvbbbrggbggvbrvbgrrbvgvgbgoogbgrrgrgrvrrvgrbbbggvvbbobobvvoobrrvvvvbrbbogrvoobogbgorvbgrbgbvbgvvvobrbbgvgborrobrrgbbrogvorggborbrgvogvrobv";

    @Test
    void part1Sample() {
        Day2 day2 = new Day2();

        assertThat(day2.solve("obbvb")).isEqualTo(16);
        assertThat(day2.solve("roygbv")).isEqualTo(11);
        assertThat(day2.solve("vbgyor")).isEqualTo(30);
        assertThat(day2.solve("vvvvvv")).isEqualTo(35);

    }

    @Test
    void part1() {
        Day2 day2 = new Day2();
        int result = day2.solve(INPUT);
        assertThat(result).isEqualTo(3485);
    }

    @Test
    void part2Sample() {
        Day2 day2 = new Day2();
        assertThat(day2.rearrange("vrvbvg")).isEqualTo("rvvvbg");
        assertThat(day2.solve("rvvvbg")).isEqualTo(33);

        assertThat(day2.solve(day2.rearrange("groovyyoyo"))).isEqualTo(55);
        assertThat(day2.solve(day2.rearrange("roygbvroygbvroygbv"))).isEqualTo(103);
    }

    @Test
    void part2() {
        Day2 day2 = new Day2();

        assertThat(day2.solve(day2.rearrange(INPUT))).isEqualTo(6013);
    }
}
