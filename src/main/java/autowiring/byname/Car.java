package autowiring.byname;

public class Car {

    private Specification specification;


    public void setSpecification(Specification specification) {
        this.specification = specification;
    }

    public void Display() {
        System.out.println("Car{" + "specification=" + specification.toString() + '}');

    }

}
