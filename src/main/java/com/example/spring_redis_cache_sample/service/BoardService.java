package com.example.spring_redis_cache_sample.service;

import com.example.spring_redis_cache_sample.dto.BoardDto.BoardResponseDto;
import com.example.spring_redis_cache_sample.dto.BoardDto.CreateBoardRequestDto;
import com.example.spring_redis_cache_sample.dto.BoardDto.UpdateBoardRequestDto;
import com.example.spring_redis_cache_sample.entity.Board;
import com.example.spring_redis_cache_sample.repository.BoardRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class BoardService {

    private final BoardRepository boardRepository;

    @Transactional
    public BoardResponseDto createBoard(CreateBoardRequestDto request) {
        log.info("게시글 생성 요청 - DB에 저장합니다.");

        Board newBoard = Board.builder()
                .title(request.title())
                .content(request.content())
                .author(request.author())
                .build();

        Board savedBoard = boardRepository.save(newBoard);

        return BoardResponseDto.builder()
                .id(savedBoard.getId())
                .title(savedBoard.getTitle())
                .content(savedBoard.getContent())
                .author(savedBoard.getAuthor())
                .build();
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "boards", key = "#boardId")
    public BoardResponseDto findBoardById(Long boardId) {
        log.info("캐시 미스 - boardId={}에 대한 게시글을 DB에서 조회합니다.", boardId);

        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new IllegalArgumentException("Board not found."));

        return BoardResponseDto.builder()
                .id(board.getId())
                .title(board.getTitle())
                .content(board.getContent())
                .author(board.getAuthor())
                .build();
    }

    @Transactional
    @CacheEvict(value = "boards", key = "#boardId")
    public BoardResponseDto updateBoard(Long boardId, UpdateBoardRequestDto request) {
        log.info("게시글 수정 요청 - boardId={}의 캐시를 제거하고 DB를 업데이트합니다.", boardId);

        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new IllegalArgumentException("Board not found."));

        board.update(request.title(), request.content());

        return BoardResponseDto.builder()
                .id(board.getId())
                .title(board.getTitle())
                .content(board.getContent())
                .author(board.getAuthor())
                .build();
    }

    @Transactional
    @CacheEvict(value = "boards", key = "#boardId")
    public void deleteBoard(Long boardId) {
        log.info("게시글 삭제 요청 - boardId={}의 캐시와 DB 데이터를 삭제합니다.", boardId);

        boardRepository.deleteById(boardId);
    }
}
