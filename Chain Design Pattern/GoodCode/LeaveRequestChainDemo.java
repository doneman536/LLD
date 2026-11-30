abstract class Approver {
    protected Approver nextApprover;

    public void setNextApprover(Approver nextApprover) {
        this.nextApprover = nextApprover;
    }

    public abstract void processRequest(int days);
}

class Supervisor extends Approver {

    @Override
    public void processRequest(int days) {
        if (days <= 3) {
            System.out.println("Supervisor approved the leave");
        } else if (this.nextApprover != null) {
            this.nextApprover.processRequest(days);
        }
    }
}

class Manager extends Approver {

    @Override
    public void processRequest(int days) {
        if (days <= 7) {
            System.out.println("Manager approved the leave");
        } else if (this.nextApprover != null) {
            this.nextApprover.processRequest(days);
        }
    }
}

class HR extends Approver {

    @Override
    public void processRequest(int days) {
        if (days <= 15) {
            System.out.println("HR approved the leave");
        } else if (this.nextApprover != null) {
            this.nextApprover.processRequest(days);
        } else {
            System.out.println(" Leave rejected ");
        }
    }
}

class Director extends Approver {

    @Override
    public void processRequest(int days) {
        if (days <= 20) {
            System.out.println("Director approved the leave");
        } else if (this.nextApprover != null) {
            this.nextApprover.processRequest(days);
        } else {
            System.out.println(" Leave rejected ");
        }
    }
}

public class LeaveRequestChainDemo {

    public static void main(String[] args) {
        Approver supervisor = new Supervisor();
        Approver manager = new Manager();
        Approver hr = new HR();
        Approver director = new Director();

        supervisor.setNextApprover(manager);
        manager.setNextApprover(hr);
        hr.setNextApprover(director);

        supervisor.processRequest(5);
        // supervisor.processRequest(10);
        supervisor.processRequest(20);
        supervisor.processRequest(25);

    }

}
