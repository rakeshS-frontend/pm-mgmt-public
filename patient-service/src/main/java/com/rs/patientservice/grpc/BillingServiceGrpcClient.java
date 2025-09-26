package com.rs.patientservice.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import com.rs.patientservice.modal.Patient;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

@Component
@Slf4j
public class BillingServiceGrpcClient extends BillingServiceGrpc.BillingServiceImplBase {

    public BillingServiceGrpcClient(
            @Value("${billing.service.address:localhost}")String serverAddress,
            @Value("${billing.service.port:9001}") int port) {
        log.info("For Grpc service, server address is {} and server port is {}",serverAddress,port);
        ManagedChannel managedChannel = ManagedChannelBuilder.forAddress(serverAddress,port)
                                  .usePlaintext().build();
        stub = BillingServiceGrpc.newBlockingStub(managedChannel);

    }
    private BillingServiceGrpc.BillingServiceBlockingStub stub;

    public BillingResponse invokeBillingProcedure(Patient savedPatient) {

        BillingRequest billingRequest = BillingRequest.newBuilder()
                .setPatientId(savedPatient.getId().toString())
                .setName(savedPatient.getName())
                .setEmail(savedPatient.getEmail())
                .build();
        BillingResponse billingResponse = stub.createBillingAccount(billingRequest);
        return billingResponse;
    }
}
