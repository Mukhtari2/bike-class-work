import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class BikeTest {

    Bike bike = new Bike(false, 0,0);

    @Before
    public void setUp() throws Exception {
    }

    @Test
    public void powerOn() {
        bike.powerOn();
        assertTrue(bike.powerStatus());
    }

    @Test
    public void powerOff() {
        bike.powerOff();
        assertFalse(bike.powerStatus());
    }

    @Test
    public void verifyGearOnlyChangesWhenBikeIsOn(){
        assertFalse(bike.powerStatus());
        bike.powerOn();
        assertTrue(bike.powerStatus());
        assertEquals(0,  bike.getGear());
        bike.changeGear();
        assertEquals(1,  bike.getGear());

    }


    @Test
    public void verifyGearWillNotChangeIfBikeIsOff(){
        assertFalse(bike.powerStatus());
        assertEquals(0, bike.getGear());
        bike.changeGear();
        assertEquals(0, bike.getGear());
    }

    @Test
    public void verifyTheSpeedOfTheBikeWhenTheBikeIsMoving(){
        assertFalse(bike.powerStatus());
        bike.powerOn();
        assertTrue(bike.powerStatus());
        assertEquals(0, bike.getGear());
        bike.changeGear();
        assertEquals(1, bike.getGear());
        assertEquals(0, bike.speedometer());
        bike.accelerate();
        assertEquals(1, bike.speedometer());
    }

    @Test
    public void verifyIfTheGearSelectionAutomaticallyChangesWhenSpeedReachesEvery10kph(){
        assertFalse(bike.powerStatus());
        bike.powerOn();
        assertTrue(bike.powerStatus());
        assertEquals(0, bike.getGear());
        bike.changeGear();
        assertEquals(1, bike.getGear());
        assertEquals(0, bike.speedometer());
        bike.accelerate();
        assertEquals(1, bike.speedometer());
        for (int i=0; i < 9; i++){
            bike.accelerate();
        }
        assertEquals(2, bike.getGear());

    }

    @Test
    public void increaseAccelerationSpeedBy2WhenTheGearEnterGearTwo(){
        assertFalse(bike.powerStatus());
        bike.powerOn();
        assertTrue(bike.powerStatus());
        assertEquals(0, bike.getGear());
        bike.changeGear();
        assertEquals(1, bike.getGear());
        assertEquals(0, bike.speedometer());
        bike.accelerate();
        assertEquals(1, bike.speedometer());
        for (int i=0; i < 9; i++){
            bike.accelerate();
        }
        assertEquals(2, bike.getGear());
        bike.accelerate();
        assertEquals(12, bike.speedometer());
        bike.accelerate();
        assertEquals(14, bike.speedometer());
        for (int i=0; i < 10; i++) {
            bike.accelerate();
        }
        assertEquals(3, bike.getGear());
    }
}