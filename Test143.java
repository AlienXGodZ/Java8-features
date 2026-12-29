public class Test143 {

    public static void main(String[] args){

        System.out.println("Task 1 Started");

        task1();

        System.out.println("Task 2 Started");

    }

    static void task1(){

        System.out.println("Task 1 Running");

        try{
            Thread.sleep(3000);
            System.out.println("THREad");
        }catch (InterruptedException e){
            e.printStackTrace();
        }

        System.out.println("Task 1 Completed");

    }

}
