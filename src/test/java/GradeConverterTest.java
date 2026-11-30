import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class GradeConverterTest {

    private GradeConverter converter;

    @Before
    public void setUp() throws Exception {
        converter = new GradeConverter();
    }

    @Test
    public void testConvert1() {
        String expected = "A";
        String autual = converter.convert(100);
        assertEquals(expected, autual);
    }
    @Test
    public void testConvert2() {
        String expected = "A";
        String autual = converter.convert(90);
        assertEquals(expected, autual);
    }

    @Test
    public void testConvert3() {
        String expected = "B";
        String autual = converter.convert(89);
        assertEquals(expected, autual);
    }
    @Test
    public void testConvert4() {
        String expected = "B";
        String autual = converter.convert(80);
        assertEquals(expected, autual);
    }

    @Test
    public void testConvert5() {
        String expected = "C";
        String autual = converter.convert(79);
        assertEquals(expected, autual);
    }
    @Test
    public void testConvert6() {
        String expected = "C";
        String autual = converter.convert(70);
        assertEquals(expected, autual);
    }

    @Test
    public void testConvert7() {
        String expected = "D";
        String autual = converter.convert(69);
        assertEquals(expected, autual);
    }
    @Test
    public void testConvert8() {
        String expected = "D";
        String autual = converter.convert(60);
        assertEquals(expected, autual);
    }

    @Test
    public void testConvert9() {
        String expected = "E";
        String autual = converter.convert(59);
        assertEquals(expected, autual);
    }
    @Test
    public void testConvert10() {
        String expected = "E";
        String autual = converter.convert(0);
        assertEquals(expected, autual);
    }
}