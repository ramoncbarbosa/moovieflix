package br.com.magodev.moovieflix.mapper;

import br.com.magodev.moovieflix.controller.request.StreamingRequest;
import br.com.magodev.moovieflix.controller.response.StreamingResponse;
import br.com.magodev.moovieflix.entity.Streaming;
import lombok.experimental.UtilityClass;

@UtilityClass
public class StreamingMapper {
    public static Streaming toStreaming(StreamingRequest streamingRequest){
        return Streaming
                .builder()
                .name(streamingRequest.name())
                .build();
    }

    public static StreamingResponse toStreamingResponse(Streaming streaming){
        return StreamingResponse
                .builder()
                .id(streaming.getId())
                .name(streaming.getName())
                .build();
    }
}
