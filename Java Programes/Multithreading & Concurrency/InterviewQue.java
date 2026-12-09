public class InterviewQue {

    InterviewQue() {
        System.out.println("Constructor");
    }

    {
        System.out.println("Instance block");
    }

    static {
        System.out.println("Static block");
    }

    public static void main(String[] args) {
        
        InterviewQue obj = new InterviewQue();

        synchronized (obj) {
            System.out.println("Synchronized block");
        }
    }
}