import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RepositoryAssign implements Repository, Runnable{


    private List<Domain> dbList = new ArrayList<>();
    private List<Domain> BackUpList = new ArrayList<>();


    public List<String> viewHome(){

        Iterator<Domain> dbListItr = this.dbList.iterator();
        List<String> showList = new ArrayList<>();
        //System.out.println("어사인리포에서 본 parId: "+main.parId);
        while(dbListItr.hasNext()){
            Domain itrDomain = dbListItr.next();

            if(itrDomain.getParId().equals(main.parId)){
                showList.add(itrDomain.getName());
                // 핵심 실수코드_01 회고: showList.add(dbListItr.next().getName());
            }
        }


        return showList;
    }

    public void create(Domain domain){
        this.dbList.add(domain);

        //setParId 작업

    }

    public Long select(String name){
        return 0L;
    }


    public void run(){

        while(true) {
            if (main.controllerStateIndex == 12) {

                Iterator<Domain> dbListItr = this.dbList.iterator();
                List<Domain> BackUpList = new ArrayList<>();

                while (dbListItr.hasNext()) {
                    BackUpList.add(dbListItr.next());
                }

                System.out.println("할당과제 - 자동백업 완료: " + BackUpList);


                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    System.out.println("자동저장 실패");
                    break;
                }
                //repository.autoBackUp();


            }
        }
    }

    public void autoBackUp(){

        Iterator<Domain> dbListItr = this.dbList.iterator();
        List<Domain> BackUpList = new ArrayList<>();

        while(dbListItr.hasNext()){
            BackUpList.add(dbListItr.next());
        }

        System.out.println("assign자동백업 완료: "+BackUpList);

    }
}
