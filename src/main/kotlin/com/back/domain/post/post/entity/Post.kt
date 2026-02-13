package com.back.domain.post.post.entity

import jakarta.persistence.*

@Entity
@SequenceGenerator(
    name = "post_seq",
    sequenceName = "POST_SEQ",
    allocationSize = 1
)
class Post(
    @field:Id
    @field:GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "post_seq"
    )
    val id: Int,
    var title: String,
    var content: String
)