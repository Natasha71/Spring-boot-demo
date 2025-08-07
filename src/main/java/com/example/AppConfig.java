@Configuration
public class AppConfig {

    @Bean
    public Car carMixedConfig(Wheel wheel, Engine engine, Accumulator accumulator, Suspension suspension) {
        Car car = new Car();
        car.setWheel(wheel);
        car.setEngine(engine);
        car.setAccumulator(accumulator);
        car.setSuspension(suspension);
        return car;
    }
}




