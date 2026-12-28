package com.ers;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;
public class Passwords {
 static String hash(char[] pw) {
  try { byte[] salt=new byte[16]; new SecureRandom().nextBytes(salt);
   PBEKeySpec s=new PBEKeySpec(pw,salt,120000,256);
   byte[] key=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(s).getEncoded();
   s.clearPassword(); return "120000:"+Base64.getEncoder().encodeToString(salt)+":"+Base64.getEncoder().encodeToString(key);
  } catch(Exception e){throw new RuntimeException(e);}
 }
 static boolean verify(char[] pw,String stored) {
  try {String[] a=stored.split(":"); byte[] salt=Base64.getDecoder().decode(a[1]), expected=Base64.getDecoder().decode(a[2]);
   PBEKeySpec s=new PBEKeySpec(pw,salt,Integer.parseInt(a[0]),expected.length*8);
   byte[] actual=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(s).getEncoded(); s.clearPassword();
   if(actual.length!=expected.length)return false; int d=0; for(int i=0;i<actual.length;i++)d|=actual[i]^expected[i]; return d==0;
  } catch(Exception e){return false;}
 }
}
