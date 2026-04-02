모든 시큐리티 설정은 우리가 SecurityFilterChain 빈을 등록하는것부터 시작이다.

세션 기반 인증을 홍대 축제로 비유해보자

홍대 축제       <=>   웹 애플리케이션

홍대생 전용 구역  <=>        인가 영역        

학생회          <=>   스프링 시큐리티

번호표         <=>   JSESSIONID

구글 시트       <=>      세션 저장소


서버가 사용자의 상태를 저장한다고 하여 Stateful이라고 한다.
그럼 기본 설정을 그냥 이용하면 될까? -> 아니다. 그렇게 되면 사용자 1명만 대응이 가능하기에 우리가
직접 SecurityFilterChain 빈을 등록해야한다.

@EnableWebSecurity 어노테이션을 통해 이 configuration 파일이 security 에 관한 파일이라고 명시해주는것이다.

기본적으로 스프링은 싱글톤 패턴을 이용한다. 하지만 시큐리티 에서는 상태가 공유되면 안된다. 
ex) 일반 사용자, 관리자 접근 이 같은 객체를 공유하면 안된다

따라서 prototype을 이용,
prototype: 매번 새로운 객체를 주입해주는 Scope
여러 SecurityFilterChain 간에 HttpSecurity 상태가 공유되면 안된다!
→ prototype scope 빈으로 HttpSecurity 생성

PasswordEncoder : 비밀번호를 암호화해서 DB가 유출되었을때 로그인 정보의 유출을 막기 위함.

// 로그인

1.로그인 요청을 authToken으로 변환한다. 이때 말하는 token은 토큰방식 로그인이 아니고, 2번에 나오는  AuthenticationManager가 다룰 수 있는 인증 객체를 의미한다

2.AuthenticationManager로 인증한다
→ 1번의 객체를 통해 인증 시도한다.
→ 실패 시 AuthenticationException!

3.현재 인증 정보를 저장한다.
→ SecurityContext가 담당

4.세션을 생성하고 JSESSIONID를 발급한다.

5.세션에 인증 정보를 저장한다

AuthenticationManager라는 빈을 선언하고 로그인 요청시 변환한 토큰을 넘겨주어야 한다.
이때 Manager는 AuthenticationConfiguration이 정의 되어있다.

UserDetailsService : 사용자 정보를 조회하는 서비스.

from 은 한개의 매개변수를 받을때, of는 여러개의 매개변수를 받아서 객체를 만들때 사용한다

getAuthorities : 해당 사용자가 인가를 할때 스프링 시큐리티가 판별할 기준
= memberRole을 스프링 시큐리티가 이해할수 있게

왜 MemberRole 의 value로 ROLE_ 이라는 접두사를 붙이는걸까?
-> 스프링 시큐리티의 hasrole() 메서드가 ROLE_을 기본값으로 기대하기 떄문에 데이터를 만들때 이 규칙에 맞춰서 만든다.

ex) 사용자가 로그인을 시도하면 DB에서 해당 사용자의 역할을 가져온다, 
작성한 코드 WebSecurityConfig에서 .hasAnyRole("REGULAR")를 만난다.
스프링 시큐리티는 내부적으로 "REGULAR" 앞에 ROLE_을 붙여서 "ROLE_REGULAR"를 만든다
이 값이 우리가 만든 MemberRole에 있는 값(ROLE_REGULAR)과 일치하므로 접근을 허용한다.

Authority(권한) : 쓰기 권한, 읽기 권한 (행위 중심)
Role(역할) : 관리자, 사용자 (그룹 중심)
스프링 시큐리티는 이 둘을 구분하기위해 Role(역할)에 관례적으로 ROLE_을 붙이자는 표준 가이드를 정해두었다.