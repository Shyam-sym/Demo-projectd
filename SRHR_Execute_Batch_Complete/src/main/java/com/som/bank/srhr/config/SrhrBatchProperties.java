package com.som.bank.srhr.config;
import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix="som.srhr")
public class SrhrBatchProperties {
 private String eligibleStatus="E", requestCreatedStatus="P", successStatus="S", failureStatus="F", unknownStatus="U"; private int technicalErrorCode=9999, chunkSize=500;
 public String getEligibleStatus(){return eligibleStatus;} public void setEligibleStatus(String v){eligibleStatus=v;}
 public String getRequestCreatedStatus(){return requestCreatedStatus;} public void setRequestCreatedStatus(String v){requestCreatedStatus=v;}
 public String getSuccessStatus(){return successStatus;} public void setSuccessStatus(String v){successStatus=v;}
 public String getFailureStatus(){return failureStatus;} public void setFailureStatus(String v){failureStatus=v;}
 public String getUnknownStatus(){return unknownStatus;} public void setUnknownStatus(String v){unknownStatus=v;}
 public int getTechnicalErrorCode(){return technicalErrorCode;} public void setTechnicalErrorCode(int v){technicalErrorCode=v;}
 public int getChunkSize(){return chunkSize;} public void setChunkSize(int v){chunkSize=v;}
}
