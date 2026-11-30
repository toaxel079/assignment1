public class Main {
    private static void reportResult(String testName, boolean success) {
        IO.println((success ? "SUCCESS: " : "FAILURE: ") + testName);
    }

    /** Tests whether a Saab95 with turbo enabled
     *  gains more speed than one without.
     */
    private static void testTurbo() {
        Saab95 slowSaab = new Saab95();
        Saab95 fastSaab = new Saab95();
        fastSaab.setTurboOn();
        slowSaab.setTurboOff();
        fastSaab.gas(0.5);
        slowSaab.gas(0.5);
        boolean result = slowSaab.getCurrentSpeed() < fastSaab.getCurrentSpeed();
        reportResult("Turbo yields more speed", result);
    }


    private static void testGas() {
        Volvo240 car = new Volvo240();

        double initialSpeed = car.getCurrentSpeed();
        car.gas(0.5);

        boolean result = car.getCurrentSpeed() > initialSpeed;
        reportResult("Gas increases speed", result);
    }

    private static void testStopEngine() {
        Volvo240 car = new Volvo240();

        car.startEngine();
        car.gas(0.5);
        car.stopEngine();

        boolean result = car.getCurrentSpeed() == 0;
        reportResult("Stop engine resets the speed", result);
    }

    private static void testMaxSpeed() {
        Volvo240 car = new Volvo240();

        for (int i = 0; i < 200; i++) {
            car.gas(1);
        }

        boolean result = car.getCurrentSpeed() == car.getEnginePower();
        reportResult("Car speed doesn't exceed engine power", result);
    }

    private static void testMovement() {
        Volvo240 car = new Volvo240();

        car.turnRight();

        boolean result = car.getDirection().equals("right");

        reportResult("Car moves right", result);
    }

    static void main() {
        testTurbo();
        testGas();
        testStopEngine();
        testMaxSpeed();
        testMovement();
    }
}