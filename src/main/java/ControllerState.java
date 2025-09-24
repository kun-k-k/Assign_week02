public abstract class ControllerState implements Runnable{

    public static RepositoryParent repositoryParent = new RepositoryParent();
    public static RepositoryBasic repositoryBasic = new RepositoryBasic();
    public static RepositoryAssign repositoryAssign = new RepositoryAssign();
    // 3

    //리포지토리 선언 & 첫 할당
    public static Repository repository = repositoryParent;

    public static Runnable doBackUpPar = repositoryParent;
    public static Runnable doBackUpBas = repositoryBasic;
    public static Runnable doBackUpAss = repositoryAssign;

    public static Thread backUpThreadPar = new Thread(doBackUpPar);
    public static Thread backUpThreadBas = new Thread(doBackUpBas);
    public static Thread backUpThreadAss = new Thread(doBackUpAss);


    public static void changeRepository(){
        //Optional처리 필요 - equals
        if (main.controllerStateIndex == 10) {
            repository = repositoryParent;

            /*
            backUpThread.interrupt();
            doBackUp = repositoryParent;
            Thread backUpThread = new Thread(doBackUp);

            backUpThread.start();

             */
        } else if (main.controllerStateIndex == 11) {
            repository = repositoryBasic;

            /*
            backUpThread.interrupt();
            doBackUp = repositoryBasic;
            Thread backUpThread = new Thread(doBackUp);

            backUpThread.start();

             */
        } else if (main.controllerStateIndex == 12) {
            repository = repositoryAssign;
            //코드실수_02 회고: 컨트 객체 바뀔 때 - 리포지토리 체인지 메서드에서 할당되는 리포 객체 확인 안함

            /*
            backUpThread.interrupt();
            doBackUp = repositoryAssign;
            Thread backUpThread = new Thread(doBackUp);

            backUpThread.start();

             */
        }
    }


    public void viewHome(){

    }

    public void create(String name){

    }

    public void select(String name){

    }

    public void run(){

        while(true) {

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println("자동저장 실패");
            }
            repository.autoBackUp();

        }

    }


}
