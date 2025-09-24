import java.util.Scanner;

public class main {

    public static volatile Long controllerStateIndex = 10L;;
    public static Long parId = 0L;


    public static void main(String[] args){

        //페이지 인덱스 선언, 초기화
        String pageIndex = "v";

        //입력값 변수 선언, 초기화
        String inV = "";


        //컨트롤러 구현체s 생성
        ControllerParent controllerParent = new ControllerParent();
        ControllerBasic controllerBasic = new ControllerBasic();
        ControllerAssign controllerAssign = new ControllerAssign();

        //컨트롤러state 객체 선언 & 첫 할당
        ControllerState controllerState = controllerParent;

        /*
        while(true){

            Scanner sc = new Scanner(System.in);


            //Optional처리 필요 - equals
            //"changeController()"
            if (main.controllerStateIndex == 10) {
                controllerState = controllerParent;
                ControllerState.changeRepository();
            } else if (main.controllerStateIndex == 11) {
                controllerState = controllerBasic;
                ControllerState.changeRepository();
            } else if (main.controllerStateIndex == 12) {
                //controllerState = controllerAssign;
                ControllerState.changeRepository();
            }





            if (pageIndex.equals("v")) {
                controllerState.viewHome();
                //System.out.println("viewHomeExd");
                inV = sc.nextLine();
                pageIndex = inV;

            } else if (pageIndex.equals("c")) {
                System.out.println("name: ");
                inV = sc.nextLine();

                //System.out.println("createExd");
                controllerState.create(inV);

                pageIndex = "v";

            } else if (pageIndex.equals("r")) {

                System.out.println("name: ");
                inV = sc.nextLine();

                //System.out.println("selectExd");
                controllerState.select(inV);

                pageIndex = "v";

                //parId = folderState.select(inV);
            }

         */


            try {
                runApp();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }



    private static void runApp() {



        //페이지 인덱스 선언, 초기화
        String pageIndex = "v";
        //입력값 변수 선언, 초기화
        String inV = "";


        //컨트롤러 구현체s 생성
        ControllerParent controllerParent = new ControllerParent();
        ControllerBasic controllerBasic = new ControllerBasic();
        ControllerAssign controllerAssign = new ControllerAssign();

        //컨트롤러state 객체 선언 & 첫 할당
        ControllerState controllerState = controllerParent;


        //스레드 생성 - 실행
        //Thread backUpThread = new Thread(ControllerState.doBackUp);
        ControllerState.backUpThreadPar.start();
        ControllerState.backUpThreadBas.start();
        ControllerState.backUpThreadAss.start();



        while(true){


            Scanner sc = new Scanner(System.in);

            //Optional처리 필요 - equals
            //"changeController()"
            if (main.controllerStateIndex == 10) {
                controllerState = controllerParent;
                ControllerState.changeRepository();
                //System.out.println("컨스인덱스 바뀜: "+main.controllerStateIndex);
            } else if (main.controllerStateIndex == 11) {
                controllerState = controllerBasic;
                ControllerState.changeRepository();
                //System.out.println("컨스인덱스 바뀜: "+main.controllerStateIndex);
            } else if (main.controllerStateIndex == 12) {
                controllerState = controllerAssign;
                ControllerState.changeRepository();
                //System.out.println("컨스인덱스 바뀜: "+main.controllerStateIndex);

            }





            if (pageIndex.equals("v")) {
                controllerState.viewHome();
                inV = sc.nextLine();

                pageIndex = inV;

            } else if (pageIndex.equals("c")) {
                System.out.println("name: ");
                inV = sc.nextLine();

                controllerState.create(inV);
                pageIndex = "v";

            } else if (pageIndex.equals("r")) {

                System.out.println("name: ");
                inV = sc.nextLine();

                controllerState.select(inV);
                pageIndex = "v";

            }else if (pageIndex.equals("H")) {

                main.controllerStateIndex = 10L;

                pageIndex = "v";
            }

        }


    }

}
