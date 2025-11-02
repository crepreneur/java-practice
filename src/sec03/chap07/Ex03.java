package sec03.chap07;

public class Ex03 {
    public static void main(String[] args) {

        // 💡 실수 다양하게 포매팅하기
        String[] fltFormats = {
                "%f",       // 1. 기본 (소수점 6자리, 0으로 메움)
                "%.2f",     // 2. 소수점 n자리까지
                "%13.2f",   // 3. 정수자리 확보, 소수자리 제한
                "%,f",      // 4
                "%+013.2f", // 5
                "%-13.2f",  // 6
        };
    }
}
