public class ControllerBasic extends ControllerState{

    private static Long seq = 1L;


    public void viewHome(){
        System.out.println("<작업종류>----------");
        System.out.println("생성(c) 선택(r) 홈(H)");
        System.out.println(repository.viewHome());
    }

    public void create(String name){
        //새로운 폴더 생성
        DomainBasic basic = new DomainBasic();
        basic.setId(seq++);
        basic.setName(name);
        basic.setParId(main.parId);
        //
        repository.create(basic);
    }

    public void select(String name){
        main.parId = repository.select(name);
        //System.out.println("parIdGotten in ConBas: "+repository.select(name));
        //System.out.println("parIdSet: "+main.parId);
        main.controllerStateIndex = 12L;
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
