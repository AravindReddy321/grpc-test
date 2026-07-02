package org.example;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import org.example.grpc.generated.SimpleRequest;
import org.example.grpc.generated.SimpleResponse;
import org.example.grpc.generated.HelloServiceGrpc;

public class GrpcPlain {

    public void test(){
        System.out.println("from grpc plain test");
    }

    public void plainTest(){
        ManagedChannel managedChannel = ManagedChannelBuilder.forAddress("grpcb.in",9000)
                            .usePlaintext()
                            .build();

        HelloServiceGrpc.HelloServiceBlockingStub stub = HelloServiceGrpc.newBlockingStub(managedChannel);

        SimpleRequest req = SimpleRequest.newBuilder()
                            .setGreeting("Hello!!")
                            .build();

        SimpleResponse res = stub.sayHello(req);

        System.out.println("hi "+res);

        managedChannel.shutdown();

    }
}