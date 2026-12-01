package day19;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FileEx01 {

	public static void main(String[] args) throws IOException {
		// Writer.txt 를 읽어들여 map 저장
		// 명단 출력 / 합계 / 평균 출력
		// 점수가 80점 이상인 학생 명단  출력 => 인원수 몇명인지 출력

		BufferedReader br = new BufferedReader(new FileReader("writer.txt"));
		Map<String, Integer> map = new HashMap<>();

		int sum = 0;
        while (true) {

    		String line = br.readLine();
        	if(line ==null) {
        		break;
        	}
            String[] arr = line.split(","); // 스트링과 인트 분리
            map.put(arr[0], Integer.parseInt(arr[1]));  //맵에 저장
        }
        

       
        System.out.println("===== 학생 명단 =====");

        int count = 0;
        int avg = 0;
       

        for (String name : map.keySet()) {
            int score = map.get(name);

            System.out.println(name + " : " + score+"점");

            sum += score;
            
          if(score >=80) {
        	  System.out.println("(성적우수자)");
        	  count++;
            }
  		Map<String, Integer> result = map.entrySet().stream()
  				.filter(n -> n.getValue() >= 80)
  				.collect(Collectors.toMap(
  						k -> k.getKey(), 
  						v->v.getValue()
  				));
  		
  		System.out.println(result);
			}
        System.out.println("합계: "+sum+"점 / 평균: "+((double)sum/map.size())+"점");
			
		br.close();
	}
}

