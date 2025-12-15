package com.itheima.consultant2.aiservice;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

@AiService(
        wiringMode = AiServiceWiringMode.EXPLICIT,//手动装配
        chatModel = "openAiChatModel",//指定模型
        streamingChatModel = "openAiStreamingChatModel",
        //chatMemory="chatMemory"//配置会话记忆对象
        chatMemoryProvider = "chatMemoryProvider",//配置会话记忆提供者
        contentRetriever = "contentRetriever",//配置向量数据库检索对象
        tools = "reservationTool"//配置工具对象
)
//@AiService
public interface ConsultantService {
    //用于聊天的方法
    //public String chat(String message);
    //@SystemMessage("你是一个时序时空模型的研究者，你专注认真")
    @SystemMessage(fromResource = "system.txt")
    //@UserMessage("你是一个时序时空模型的研究者，你专注认真!{{msg}}")
    public Flux<String> chat(/*@V("msg")*/@MemoryId String memoryId,@UserMessage String message);
}
