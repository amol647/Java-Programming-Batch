package JavaProgrammingBatch;

import java.util.HashMap;
import java.util.Map;

class FrequencyOfEachharacter
{
	public static void main(String[] args) {


		String str = "Amol Shardul";
		
		Map<Character,Integer> freq = new HashMap<>();
		{	
		for(char ch: str.toCharArray())
		{
			if(freq.containsKey(ch)) {
				int frq = freq.get(ch);
				frq++;
				freq.put(ch, frq);
			}
			else {
				freq.put(ch, 1);
			}
		}
		
		System.out.println(freq);
		}

		
		//concatenate the key value pair
		
		String res="";
		
			for(char ch : freq.keySet())
			{
				res = ch+""+freq.get(ch);
				System.out.print(res);
			}

			
	}
}














































//StringBuilder concat = new StringBuilder();
//
//for(Map.Entry<Character, Integer> entry : freq.entrySet())
//{
//	concat.append(entry.getKey()).append(entry.getValue());
//	System.out.println(concat);
//}