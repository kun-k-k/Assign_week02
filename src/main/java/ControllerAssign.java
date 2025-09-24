public class ControllerAssign extends ControllerState{

    private static Long seq = 1L;


    public void viewHome(){
        System.out.println("<할당과제>----------");
        System.out.println("생성(c) 선택(r) 홈(H)");
        System.out.println(repository.viewHome());
    }

    public void create(String name){
        //새로운 폴더 생성
        DomainAssign assign = new DomainAssign();
        assign.setId(seq++);
        assign.setName(name);
        assign.setParId(main.parId);
        //
        repository.create(assign);
    }

    public void select(String name){
        //main.parId = repository.select(name);
        //main.controllerStateIndex = 12L;
    }

    /*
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

     */

}
