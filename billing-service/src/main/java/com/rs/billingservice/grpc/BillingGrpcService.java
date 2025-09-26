package com.rs.billingservice.grpc;

import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
@AllArgsConstructor
@Slf4j
public class BillingGrpcService extends BillingServiceGrpc.BillingServiceImplBase {

    @Override
    public void createBillingAccount(BillingRequest request,
                                     StreamObserver<BillingResponse> billingResponseStreamObserver) {
        log.info("Billing GRPC service received the billing request {}",request);
        BillingResponse billingResponse = BillingResponse.newBuilder()
                .setAccountId(request.getPatientId())
                .setStatus(request.getEmail())
                .build();
        System.out.println("Request Here "+request);

        billingResponseStreamObserver.onNext(billingResponse);
        billingResponseStreamObserver.onCompleted();
    }
}



//4.36.04