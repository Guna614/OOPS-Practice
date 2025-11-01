package polymorphim;

public class Bank {
    double getRateOfInterest() {
        return 5.0;
    }
}

class HDFC extends Bank {
    @Override
    double getRateOfInterest() {
        return 7.5;
    }
}

class SC extends Bank {
    @Override
    double getRateOfInterest() {
        return 7.0;
    }
}

class Main {
    public static void main(String[] args) {
        Bank b1 = new HDFC();
        Bank b2 = new SC();

        System.out.println("Rate of interest from HDFC: " + b1.getRateOfInterest());
        System.out.println("Rate of interest from SC: " + b2.getRateOfInterest());
    }
}