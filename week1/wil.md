인증(Authentication) : 너 누구야를 묻는 것 -> 로그인
인가(Authorization) : 너 여기 들어갈 수 있어를 묻는 것 -> 접근 제어 ex) gdg사이트 관리자 페이지 접근 권한

Spring Security : spring 환경에서 인증/인가를 담당해주는 것 비유하자면 건물 보안 시스템
인증 -> Spring Security가 신분증을 확인 -> 출입증 발급
인가 -> Spring Security가 출입증을 확인 -> 이때 아무데나 출입할 수 있는것은 아님 ex) 출입증을 가지고 서버실에 들어갈 수는 없는것처럼

서블릿 필터 : Spring Secutity가 사용하는 기술 -> 필터라는 이름 답게 요청과 응답을 가로채서 전처리/후처리 하는 장치이다.
Spring Security가 없더라도 Spring Boot에서 기본적으로 사용된다. ex) 요청로깅, 인코딩 설정
Spring Security 동작 방식: Spring Security는 서블릿 필터를 엮어서 만든 FilterChain을 구현하고 기존에 존재하던 서블릿 필터들 사이에 해당 chain을 끼워 넣는다 -> 이 필터 이름을 Security Filter Chain이라고 한다.

Spring Security 인증 흐름은 어떻게 이루절까?
사용자가 로그인 요청을 보냄 -> 인증필터가 이를 가로챔 -> AuthenticationManager(매니저)를 통해 이동 -> DB에서 실제 회원 정보를 조회하고 비밀번호를 비교한다 -> 맞으면 인증성공! OR 틀리면 에러 반환
다음에는 해당 과정이 생략됨 (나중에 구현으로 확인)

인증이 끝나면 접근 권한을 확인한다
ex) /admin -> ADMIN 역할만 접근 가능(hasRole("ADMIN)) , /mypage -> 로그인한 사람만 접근가능(Authenticated) , 나머지 -> 누구나 접근 가능(permitAll)

DTO 타입을 record로 설계하면 좋은점
record는 자동으로 private final을 필드에 선언하기에 각 인스턴스마다 값이 변경되지 않는다. 이러한 특성 덕에 객체 내부 값들이 변경되지 않는것을 원칙으로 하는 DTO 계층이 더욱 편리하게 선언 할 수 있어졌다.
Getter, equals()등등을 자동으로 제공하니까 기본 클래스 타입으로 선언할때와 비교해서 코드가 훨씬 간결해진다.
getPassword()를 사용해서 password값을 받았던 기본 타입과 다르게 .password() 만 사용하면 자동으로 Getter가 사용되어 이 부분에서도 더욱 간결해졌다.

- from 을 사용해서 어떤 클래스의 인스턴스를 입력 받는지 더욱 간단하게 할 수 있었다.
ex) MemberInfoResponse response = MemberInfoResponse.from(member);
