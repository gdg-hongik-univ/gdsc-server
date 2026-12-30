package com.gdschongik.gdsc.domain.statistic.application;

import static com.gdschongik.gdsc.global.common.constant.TestProjectTrackConstant.PROJECT_TRACK_SEMESTER;
import static com.gdschongik.gdsc.global.exception.ErrorCode.*;
import static org.assertj.core.api.Assertions.*;

import com.gdschongik.gdsc.domain.common.model.SemesterType;
import com.gdschongik.gdsc.domain.common.vo.Semester;
import com.gdschongik.gdsc.domain.member.domain.Member;
import com.gdschongik.gdsc.domain.statistic.domain.CommunityStatistic;
import com.gdschongik.gdsc.global.exception.CustomException;
import com.gdschongik.gdsc.helper.IntegrationTest;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

class CommunityStatisticServiceTest extends IntegrationTest {

    @Autowired
    private CommunityStatisticService communityStatisticService;

    @Nested
    class 커뮤니티_통계_갱신시 {

        @Test
        void 성공한다() {
            // given
            createCommunityStatistic(0, 0, 1);
            createAssociateMember();
            createProjectTrack(Semester.of(2026, SemesterType.FIRST), 2);
            createProjectTrack(PROJECT_TRACK_SEMESTER, 2);

            // when
            communityStatisticService.updateCommunityStatistic();

            // then
            CommunityStatistic statistic = getCommunityStatistic();
            assertThat(statistic.getTotalMemberCount()).isEqualTo(1);
            assertThat(statistic.getTotalProjectCount()).isEqualTo(4);
            assertThat(statistic.getTotalSeminarCount()).isEqualTo(1);
        }

        @Test
        void 커뮤니티_통계가_존재하지_않으면_실패한다() {
            // when & then
            assertThatThrownBy(() -> communityStatisticService.updateCommunityStatistic())
                    .isInstanceOf(CustomException.class)
                    .hasMessage(COMMUNITY_STATISTIC_NOT_FOUND.getMessage());
        }
    }

    @Nested
    class 누적_세미나_수_갱신시 {

        @Test
        void 성공한다() {
            // given
            createCommunityStatistic(0, 0, 0);

            Member adminMember = createAdminMember();

            Integer newTotalSeminarCount = 5;

            // when
            communityStatisticService.updateTotalSeminarCount(adminMember.getDiscordUsername(), newTotalSeminarCount);

            // then
            Integer totalSeminarCount = getCommunityStatistic().getTotalSeminarCount();
            assertThat(totalSeminarCount).isEqualTo(newTotalSeminarCount);
        }

        @Test
        void 어드민이_아니라면_실패한다() {
            // given
            createCommunityStatistic(0, 0, 0);

            Member member = createAssociateMember();

            Integer newTotalSeminarCount = 5;

            // when & then
            assertThatThrownBy(() -> communityStatisticService.updateTotalSeminarCount(
                            member.getDiscordUsername(), newTotalSeminarCount))
                    .isInstanceOf(CustomException.class)
                    .hasMessage(INVALID_ROLE.getMessage());
        }
    }

    private CommunityStatistic getCommunityStatistic() {
        return communityStatisticRepository
                .findTopByOrderByIdAsc()
                .orElseThrow(() -> new CustomException(COMMUNITY_STATISTIC_NOT_FOUND));
    }
}
