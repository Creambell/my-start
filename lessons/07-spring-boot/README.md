# Spring Boot 프로젝트별 비교

각 스냅샷의 build.gradle → Application → Controller → Service → Mapper → 화면·테스트를 읽습니다.

**연습**　게시판 조회를 버전별로 비교한 뒤 첨부파일·인터셉터·로그가 어디에 붙는지 찾아보세요.

### Spring Boot 스냅샷

아래 번호는 파일을 읽는 순서입니다. 자료에 남은 폴더·ZIP 이름으로 구분했으며 버전의 작성 날짜나 선후관계는 확인하지 않았습니다.

- [01-workspace](01-workspace/) · `8_SpringBoot_workspace/1_SpringBoot` · 39개 파일
- [02-workspace-g](02-workspace-g/) · `8_SpringBoot_workspace(g)/1_SpringBoot` · 61개 파일
- [03-snapshot](03-snapshot/) · `1_SpringBoot(s)/1_SpringBoot` · 63개 파일
- [04-final-study](04-final-study/) · `final-study/1_SpringBoot` · 24개 파일
- [05-basic-study-snapshot](05-basic-study-snapshot/) · `1_SpringBoot(s)/basic_study` · 91개 파일
- [06-basic-study](06-basic-study/) · `basic_study` · 91개 파일
- [07-basic-study-backup](07-basic-study-backup/) · `basic_study_backup/basic_study` · 78개 파일
- [08-dev01-zip](08-dev01-zip/) · `1_SpringBoot_dev01.zip` · 25개 파일
- [09-rev10-zip](09-rev10-zip/) · `1_SpringBoot_rev10.zip` · 62개 파일
- [10-snapshot-zip](10-snapshot-zip/) · `1_SpringBoot(s)/1_SpringBoot.zip` · 63개 파일
- [11-basic-study-zip](11-basic-study-zip/) · `1_SpringBoot(s)/basic_study.zip` · 92개 파일
- [12-basic-backup-zip](12-basic-backup-zip/) · `basic_study_backup/basic_study.zip` · 78개 파일
- [13-basic-dev-zip](13-basic-dev-zip/) · `basic_study_dev/basic_study.zip` · 78개 파일

## 개념과 복습 순서

- Spring Boot의 Application 클래스는 앱을 시작합니다. build.gradle은 Java 및 의존성 구성을 확인하는 출발점입니다.
- 01-workspace에서 게시판 목록 요청을 먼저 따라간 뒤 같은 Controller를 다른 스냅샷에서 찾아보세요. 비교 항목은 URL, 입력, 서비스 호출, 모델 키, 뷰 이름입니다.
- 한 스냅샷 안에서 Controller·Service·Mapper·템플릿을 연결하세요. 서로 다른 스냅샷의 파일을 섞으면 메서드와 템플릿 구성이 맞지 않을 수 있습니다.

## 대표 예제 보충 설명

예제 링크를 열면 기존 주석을 코드와 함께 볼 수 있습니다. 아래 설명은 학습용으로 추가했습니다.

- [BoardController.java L36](01-workspace/src/main/java/com/kh/spring/board/controller/BoardController.java#L36) · 기존 주석의 ‘view이동 + 데이터 이동’은 boardList라는 뷰 이름 반환과 list·pi·loc 모델 데이터 전달을 가리킵니다. 요청의 page 기본값 1에서 서비스 호출까지 따라가 보세요.
- [BoardController.java L82](01-workspace/src/main/java/com/kh/spring/board/controller/BoardController.java#L82) · bId와 page를 요청 파라미터에서 받아 상세 조회를 시작합니다. 서비스에서 받은 Board가 모델 속성 b로 화면에 전달되는 지점을 찾아보세요.
- [board-mapper.xml L14](01-workspace/src/main/resources/mappers/board-mapper.xml#L14) · namespace는 매퍼 인터페이스를, select의 id는 호출할 메서드를 연결합니다. resultType으로 지정한 Board에 결과가 매핑되는 흐름을 함께 보세요.
