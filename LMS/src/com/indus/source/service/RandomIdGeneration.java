package com.indus.source.service;

import java.security.SecureRandom;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.codec.digest.DigestUtils;

public class RandomIdGeneration {
	public static void main(String[] args) {
		RandomIdGeneration r= new RandomIdGeneration();
		
	}
	public int PayidGeneration() {
		 Random random = new Random(System.currentTimeMillis());	
		 
		int temrandom = random.nextInt(98761234);
		return temrandom;
	}
	public static String createId() {
		 String ts = String.valueOf(System.currentTimeMillis());
		AtomicLong atomicCounter = new AtomicLong();
        String currentCounter = String.valueOf(atomicCounter.getAndIncrement());
        String uniqueId = UUID.randomUUID().toString();

        return uniqueId + "-" + currentCounter + "-" +ts;
    }
	
	public String trackIdGeneration() {
	    String ts = String.valueOf(System.currentTimeMillis());
	    String rand = UUID.randomUUID().toString();
	    return DigestUtils.shaHex(ts + rand).toUpperCase();
	}
	public String transactionIdGeneration() {
	    String ts = String.valueOf(System.currentTimeMillis());
	    String rand = UUID.randomUUID().toString();
	    AtomicLong atomicCounter = new AtomicLong();
        String currentCounter = String.valueOf(atomicCounter.getAndIncrement());
	    return DigestUtils.shaHex(ts + rand+currentCounter).toUpperCase();
	}
	
	 public synchronized String generateSID() {
		 SecureRandom random = new SecureRandom();
         long longToken = Math.abs( random.nextLong() );
         String ran = Long.toString( longToken, 16 ).toUpperCase();
         return ran;
}
	 
	 public synchronized String generateToken2() {
		 SecureRandom random = new SecureRandom();
         long longToken = Math.abs( random.nextLong() );
         String ran = Long.toString( longToken, 16 );
         return ran;
}
	 public int AuthidGeneration() {
		 Random random = new Random(System.currentTimeMillis());	
		 int temrandom = random.nextInt(200000000);
		return temrandom;
	}
}
