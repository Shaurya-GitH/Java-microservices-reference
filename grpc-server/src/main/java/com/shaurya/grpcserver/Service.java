package com.shaurya.grpcserver;

import com.shaurya.proto.HelloGrpc;
import com.shaurya.proto.HelloReply;
import com.shaurya.proto.HelloRequest;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class Service extends HelloGrpc.HelloImplBase {

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
        String name=request.getName();
        String reply="Hello "+name+"!";
        responseObserver.onNext(HelloReply.newBuilder().setMessage(reply).build());
        responseObserver.onCompleted();
    }
}
