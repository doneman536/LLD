
interface Patient {
    void accept(Visitor visitor);
}

class ChildPatient implements Patient {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class AdultPatient implements Patient {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

class SeniorPatient implements Patient {
    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}

interface Visitor {
    void visit(ChildPatient childPatient);

    void visit(AdultPatient adultPatient);

    void visit(SeniorPatient seniorPatient);
}

class DiagnosingVisitor implements Visitor {

    @Override
    public void visit(ChildPatient childPatient) {
        System.out.println("Diagnosing child patient with");
    }

    @Override
    public void visit(AdultPatient adultPatient) {
        System.out.println("Diagnosing adult patient with");
    }

    @Override
    public void visit(SeniorPatient seniorPatient) {
        System.out.println("Diagnosing senior patient with");
    }
}

class BillingVisitor implements Visitor {

    @Override
    public void visit(ChildPatient childPatient) {
        System.out.println("Billing child patient");
    }

    @Override
    public void visit(AdultPatient adultPatient) {
        System.out.println("Billing adult patient");
    }

    @Override
    public void visit(SeniorPatient seniorPatient) {
        System.out.println("Billing senior patient");
    }
}

public class HospitalVistor {

    public static void main(String[] args) {
        Visitor visitor = new DiagnosingVisitor();
        Patient childPatient = new ChildPatient();
        childPatient.accept(visitor);

    }

}
