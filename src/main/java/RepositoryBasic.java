import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RepositoryBasic implements Repository, Runnable{

    //코드실수_02 회고: 개별 db리스트 퍼블릭 선언 -> 캡슐화 안됨
    private List<Domain> dbList = new ArrayList<>();
    private List<Domain> BackUpList = new ArrayList<>();


    public List<String> viewHome(){

        Iterator<Domain> dbListItr = this.dbList.iterator();
        List<String> showList = new ArrayList<>();
        //System.out.println("베이직리포에서 본 parId: "+main.parId);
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
        Iterator<Domain> dbListItr = this.dbList.iterator();
        Long parIdGotten = 0L;

        while(dbListItr.hasNext()){
            Domain itrDomain = dbListItr.next();
            if(itrDomain.getName().equals(name)){
                parIdGotten = itrDomain.getId();
                //System.out.println("parIdGotten: "+parIdGotten+"+"+itrDomain.getName());

            }
        }
        return parIdGotten;
    }


    public void run() {


        while(true){


            /*
             코드실수 회고: 스레드에서 인덱스 값 못읽음
             why: JIT이 불변값 판단 -> JIT컴파일링


             */

            //System.out.println("베이직 무한루프 실행은 중");
            /*
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("무한루프 실패");
                break;
            }
             */

            if(main.controllerStateIndex == 11) {

                Iterator<Domain> dbListItr = this.dbList.iterator();
                List<Domain> BackUpList = new ArrayList<>();

                while (dbListItr.hasNext()) {
                    BackUpList.add(dbListItr.next());
                }

                System.out.println("작업종류 - 자동백업 완료: " + BackUpList);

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

        System.out.println("basic자동백업 완료: "+BackUpList);
    }
}
