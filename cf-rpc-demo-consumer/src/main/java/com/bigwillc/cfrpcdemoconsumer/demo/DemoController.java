package com.bigwillc.cfrpcdemoconsumer.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @author bigwillc on 2025/3/17
 */
@RestController
@RequestMapping("/d1")
public class DemoController {

    @PostMapping("/threadLeak")
    public String threadLeak() {
        // 创建一个线程池
        // 每次请求都会创建一个新的线程池，但不会关闭
        ExecutorService executorService = Executors.newFixedThreadPool(20);

        executorService.submit(() -> {
            try {
                Thread.sleep(100); // 模拟任务执行
                System.out.println("Task executed by: " + Thread.currentThread().getName());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        return "Thread pool created but not closed!";

    }
}
