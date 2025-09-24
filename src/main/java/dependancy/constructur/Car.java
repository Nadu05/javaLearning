package dependancy.constructur;

public class Car {

    private Specification specification;

    public Car(Specification specification) {
        this.specification = specification;
    }


    public void Display() {
        System.out.println("Car{" + "specification=" + specification.toString() + '}');

    }

}
