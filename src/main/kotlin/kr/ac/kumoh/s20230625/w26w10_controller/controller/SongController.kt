package kr.ac.kumoh.s20230625.w26w10_controller.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class SongController {
    //val title = "Cosmic Echo"
    val title = listOf("Cosmic Echo", "Neon Fever", "Velvet Bitter", "소란스러운 비밀")

    @GetMapping("/songs")
    fun getSongs(): List<String> {
        return title
    /*
    - 간단한 버전
    fun getSongs(): List<String> = title
    - 더 간단한 버전
    fun getSongs() = title
    */
    }
}
