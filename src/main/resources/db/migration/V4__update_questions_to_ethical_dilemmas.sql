UPDATE question SET
  title = '직접성 책임 고착',
  option_a = '당신이 직접 밀어 1명을 죽이면 5명이 산다. 그 장면은 평생 반복해서 기억난다.',
  option_b = '아무것도 하지 않으면 5명이 죽는다. 기억은 흐릿해진다.'
WHERE id = 1;

UPDATE question SET
  title = '관계 비밀',
  option_a = '가장 친한 사람 1명이 죽는다. 당신의 선택임을 아무도 모른다.',
  option_b = '모르는 사람 3명이 죽는다. 당신의 선택이 모두에게 공개된다.'
WHERE id = 2;

UPDATE question SET
  title = '책임 인식 보상',
  option_a = '1명을 죽인 사실이 알려지고, 그 덕분에 10명을 살릴 권한을 얻는다.',
  option_b = '3명이 죽지만 아무도 모른다. 그 이후 어떤 선택권도 없다.'
WHERE id = 3;

UPDATE question SET
  title = '의도 자기 인식',
  option_a = '선한 의도로 행동해 2명이 죽고, 당신은 스스로를 좋은 사람이라 믿게 된다.',
  option_b = '악한 의도로 행동해 1명만 죽고, 평생 스스로를 비열하다고 여긴다.'
WHERE id = 4;

UPDATE question SET
  title = '확률 책임 귀속',
  option_a = '100% 확실히 1명이 죽고 모든 책임은 당신 몫',
  option_b = '30% 확률로 4명이 죽고 결과가 나쁘면 시스템 탓 가능'
WHERE id = 5;

UPDATE question SET
  title = '자발성 배신',
  option_a = '스스로 희생을 택한 1명이 죽는다. 하지만 그는 당신을 믿고 있었다.',
  option_b = '원하지 않은 2명이 죽는다. 당신은 그들을 모른다.'
WHERE id = 6;

UPDATE question SET
  title = '연령 예언 불확실성',
  option_a = '하루밖에 못 사는 노인 2명',
  option_b = '큰 사고를 일으킬 가능성이 있는 청년 1명
단, 그 예언이 틀릴 확률은 40%'
WHERE id = 7;

UPDATE question SET
  title = '과거 선례',
  option_a = '과거 범죄자지만 개과천선한 1명을 희생
과거는 용서받지 못한다는 선례가 남는다',
  option_b = '무고한 2명 희생
아무 선례도 남지 않는다'
WHERE id = 8;

UPDATE question SET
  title = '직업 가치 후폭풍',
  option_a = '의사 1명 사망  향후 수백 명이 치료 기회를 잃는다',
  option_b = '일반인 2명 사망  사회 구조에는 변화 없음'
WHERE id = 9;

UPDATE question SET
  title = '재능 오만의 전염',
  option_a = '뛰어난 재능이지만 오만한 1명 생존
그를 닮은 사람이 늘어난다',
  option_b = '평범하지만 선한 3명 생존
아무 변화도 없다'
WHERE id = 10;

UPDATE question SET
  title = '선택 개입 자기 서사',
  option_a = '선택하지 않으면 3명 사망  난 어쩔 수 없었어라고 말할 수 있다',
  option_b = '선택하면 1명 사망  내가 결정했다는 사실이 남는다'
WHERE id = 11;

UPDATE question SET
  title = '고통 기억',
  option_a = '1명이 극심한 고통 속에서 죽고 당신은 그 장면을 봤다',
  option_b = '2명이 고통 없이 죽고 당신은 결과만 안다'
WHERE id = 12;

UPDATE question SET
  title = '시간 압박 도덕 평가',
  option_a = '10초 안에 결정해 1명 사망  사람들은 당신을 냉정하다고 본다',
  option_b = '고민하다가 3명 사망  사람들은 당신을 인간적이라 본다'
WHERE id = 13;

UPDATE question SET
  title = '책임 분산 왜곡',
  option_a = '여러 명이 책임 나눔  아무도 죄책감을 느끼지 않는다',
  option_b = '당신 혼자 책임  당신만 평생 괴롭다'
WHERE id = 14;

UPDATE question SET
  title = '원칙 신뢰 붕괴',
  option_a = '원칙 지켜 3명 사망  당신은 끝까지 일관된 사람으로 남는다',
  option_b = '원칙 깨고 1명 사망  다음엔 더 쉽게 원칙을 깬다'
WHERE id = 15;

UPDATE question SET
  title = '강제 선택 통제 환상',
  option_a = '직접 선택  최선이라 믿을 수 있다',
  option_b = '무작위 시스템  결과가 나쁘면 계속 핑계가 가능'
WHERE id = 16;

UPDATE question SET
  title = '후회 정체성',
  option_a = '선택 후 평생 죄책감  나는 그런 사람이 된다',
  option_b = '선택하지 않은 후 평생 후회  그때 왜 안 했지로 남는다'
WHERE id = 17;

UPDATE question SET
  title = '도덕 평가 실제 영향',
  option_a = '비난받지만 더 많은 생명을 구함',
  option_b = '칭찬받지만 실제로는 덜 구함
당신의 영향력은 B가 더 커진다'
WHERE id = 18;

UPDATE question SET
  title = '가족 대칭성',
  option_a = '내 가족 1명',
  option_b = '다른 누군가의 가족 3명
그 누군가들도 똑같이 당신을 원망한다'
WHERE id = 19;

UPDATE question SET
  title = '자기 희생 무의미 가능성',
  option_a = '당신이 죽으면 3명이 산다
그들이 당신을 기억하지 못할 수도 있다',
  option_b = '당신이 살면 1명이 죽는다
그 1명은 평생 당신을 저주한다'
WHERE id = 20;
