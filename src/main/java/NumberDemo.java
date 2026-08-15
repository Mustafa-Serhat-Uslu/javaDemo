public class NumberDemo {

    static void main() {

        double exam1 = 87.5;
        double exam2 = 100.0;
        double exam3 = 66.50;

        double gradeAverage = (exam1 + exam2 + exam3) / 3;

        System.out.println("gradeAverage:" + gradeAverage);

        //format the output
        String formattedAvg = String.format("%.2f", gradeAverage);
        System.out.println("formatted average:: " + formattedAvg);

        String gg = "somethign";

        switch (gg){
            case "somethign":
                System.out.println("ff");

            case "somethigns":
                System.out.println("cagabu");
                break;
            default:
                System.out.println("sdfsf");
        }


    }
}
